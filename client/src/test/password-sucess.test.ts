import { isPasswordValid } from "@/utils/password";

describe("Password Validation", () => {
  it("should validate a strong password", () => {
    expect(isPasswordValid("Senha@123")).toBe(true);
  });
});