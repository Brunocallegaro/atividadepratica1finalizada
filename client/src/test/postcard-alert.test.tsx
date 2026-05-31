import { render, screen, fireEvent } from "@testing-library/react";
import PostCard from "@/components/PostCard";

describe("PostCard Alert", () => {
  it("should alert guest user", () => {
    window.alert = jest.fn();

    render(
      <PostCard
        post={{
          id: 1,
          title: "Post",
          body: "Body",
          liked: false,
        }}
        isAuthenticated={false}
        onLike={jest.fn()}
      />
    );

    fireEvent.click(screen.getByText("Curtir"));

    expect(window.alert).toHaveBeenCalledWith(
      "Você precisa estar autenticado para curtir posts!"
    );
  });
});