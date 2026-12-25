const assert = require('node:assert/strict');
const { test } = require('node:test');
const { hashPassword, isValidPassword, verifyPassword } = require('../passwords');

test('password hashes verify only the matching password', async () => {
  const first = await hashPassword('correct horse battery staple');
  const second = await hashPassword('correct horse battery staple');

  assert.notEqual(first.salt, second.salt);
  assert.equal(await verifyPassword('correct horse battery staple', first), true);
  assert.equal(await verifyPassword('incorrect password', first), false);
});

test('password validation enforces the documented limits', () => {
  assert.equal(isValidPassword('short'), false);
  assert.equal(isValidPassword('long-enough-password'), true);
  assert.equal(isValidPassword('a'.repeat(129)), false);
  assert.equal(isValidPassword(null), false);
});
