import { render, screen } from "@testing-library/react";
import PostCard from "@/components/PostCard";

describe("PostCard", () => {
  it("should render title and body", () => {
    render(
      <PostCard
        post={{
          id: 1,
          title: "Titulo",
          body: "Conteudo",
          liked: false,
        }}
        isAuthenticated={false}
        onLike={jest.fn()}
      />
    );

    expect(screen.getByText("Titulo")).toBeInTheDocument();
    expect(screen.getByText("Conteudo")).toBeInTheDocument();
  });
});