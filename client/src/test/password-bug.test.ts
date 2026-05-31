import { isPasswordValid } from "@/utils/password";

describe("Password Validation Bug", () => {
  it("should accept password with exactly 8 chars", () => {
    expect(isPasswordValid("Aa@12345")).toBe(true);
  });
});