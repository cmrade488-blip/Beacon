import { initializeTestEnvironment, assertFails, assertSucceeds, RulesTestEnvironment } from '@firebase/rules-unit-testing';
import { readFileSync } from 'fs';
import { doc, getDoc, setDoc, updateDoc } from 'firebase/firestore';

let env: RulesTestEnvironment;

beforeAll(async () => {
  env = await initializeTestEnvironment({
    projectId: 'demo-beacon',
    firestore: { rules: readFileSync(__dirname + '/../firestore.rules', 'utf8') },
  });
});
afterAll(async () => { await env.cleanup(); });
beforeEach(async () => {
  await env.clearFirestore();
  await env.withSecurityRulesDisabled(async (ctx) => {
    const db = ctx.firestore();
    await setDoc(doc(db, 'devices/dev1'), { ownerUid: 'alice', name: 'Alice phone' });
    await setDoc(doc(db, 'deviceViewers/dev1'), { uids: ['alice', 'bob'] });
    await setDoc(doc(db, 'groups/g1'), { ownerUid: 'alice', name: 'Family' });
    await setDoc(doc(db, 'groups/g1/members/alice'), { role: 'OWNER' });
    await setDoc(doc(db, 'sosEvents/s1'), { uid: 'alice', recipientUids: ['bob'] });
    await setDoc(doc(db, 'sosEvents/s1/recipients/bob'), { delivered: true });
  });
});

describe('devices', () => {
  test('owner can read', async () => {
    await assertSucceeds(getDoc(doc(env.authenticatedContext('alice').firestore(), 'devices/dev1')));
  });
  test('listed viewer can read', async () => {
    await assertSucceeds(getDoc(doc(env.authenticatedContext('bob').firestore(), 'devices/dev1')));
  });
  test('stranger cannot read', async () => {
    await assertFails(getDoc(doc(env.authenticatedContext('eve').firestore(), 'devices/dev1')));
  });
  test('unauthenticated cannot read', async () => {
    await assertFails(getDoc(doc(env.unauthenticatedContext().firestore(), 'devices/dev1')));
  });
  test('owner cannot change ownerUid', async () => {
    await assertFails(updateDoc(doc(env.authenticatedContext('alice').firestore(), 'devices/dev1'), { ownerUid: 'eve' }));
  });
  test('viewer cannot write device', async () => {
    await assertFails(updateDoc(doc(env.authenticatedContext('bob').firestore(), 'devices/dev1'), { name: 'x' }));
  });
});

describe('fan-out collections are server-only', () => {
  test('client cannot write deviceViewers', async () => {
    await assertFails(setDoc(doc(env.authenticatedContext('eve').firestore(), 'deviceViewers/dev1'), { uids: ['eve'] }));
  });
  test('client cannot write invites', async () => {
    await assertFails(setDoc(doc(env.authenticatedContext('alice').firestore(), 'invites/abc'), { groupId: 'g1' }));
  });
  test('client cannot add themselves to a group', async () => {
    await assertFails(setDoc(doc(env.authenticatedContext('eve').firestore(), 'groups/g1/members/eve'), { role: 'MEMBER' }));
  });
});

describe('sosEvents', () => {
  test('sender can read, recipient can read, stranger cannot', async () => {
    await assertSucceeds(getDoc(doc(env.authenticatedContext('alice').firestore(), 'sosEvents/s1')));
    await assertSucceeds(getDoc(doc(env.authenticatedContext('bob').firestore(), 'sosEvents/s1')));
    await assertFails(getDoc(doc(env.authenticatedContext('eve').firestore(), 'sosEvents/s1')));
  });
  test('cannot create SOS as someone else', async () => {
    await assertFails(setDoc(doc(env.authenticatedContext('eve').firestore(), 'sosEvents/s2'), { uid: 'alice' }));
  });
  test('sender cannot rewrite recipientUids', async () => {
    await assertFails(updateDoc(doc(env.authenticatedContext('alice').firestore(), 'sosEvents/s1'), { recipientUids: ['alice', 'eve'] }));
  });
  test('recipient can acknowledge only ack fields', async () => {
    const ref = doc(env.authenticatedContext('bob').firestore(), 'sosEvents/s1/recipients/bob');
    await assertSucceeds(updateDoc(ref, { acknowledgedAt: 1, response: 'ON_MY_WAY' }));
    await assertFails(updateDoc(ref, { delivered: false }));
  });
});

describe('commands', () => {
  test('can create only as self with PENDING status', async () => {
    const db = env.authenticatedContext('alice').firestore();
    await assertSucceeds(setDoc(doc(db, 'commands/c1'), { issuedByUid: 'alice', targetDeviceId: 'dev1', type: 'RING', status: 'PENDING' }));
    await assertFails(setDoc(doc(db, 'commands/c2'), { issuedByUid: 'bob', targetDeviceId: 'dev1', type: 'RING', status: 'PENDING' }));
    await assertFails(setDoc(doc(db, 'commands/c3'), { issuedByUid: 'alice', targetDeviceId: 'dev1', type: 'RING', status: 'DONE' }));
  });
});
