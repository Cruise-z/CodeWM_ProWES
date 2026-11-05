"""
A minimal headless demonstration of the Flappy Bird game.
This file serves as the runtime entry point and provides a basic
demonstration of the deterministic game mechanics without GUI or real-time input.
"""

from flappy_bird_game import Game


def main():
    """Run a simple demonstration of the Flappy Bird game."""
    # Initialize game with standard dimensions and parameters
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )

    # Add some pipes deterministically
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    game.add_pipe(x=500, width=50, gap_y=200, gap_size=150)
    game.add_pipe(x=700, width=50, gap_y=300, gap_size=150)

    print("Starting Flappy Bird demonstration...")
    print(f"Initial score: {game.score}")
    print(f"Initial bird position: ({game.bird.x}, {game.bird.y})")
    print(f"Initial bird velocity: {game.bird.vy}")
    print()

    # Run a few steps to demonstrate gameplay
    for step in range(10):
        print(f"Step {step + 1}:")
        
        # Perform a flap every other step to demonstrate bird control
        if step % 2 == 0:
            game.flap()
            print("  Bird flapped!")
        
        # Step the game forward
        game.step()
        
        # Print game state
        print(f"  Bird position: ({game.bird.x:.1f}, {game.bird.y:.1f})")
        print(f"  Bird velocity: {game.bird.vy:.1f}")
        print(f"  Score: {game.score}")
        print(f"  Game state: {game.state}")
        
        # Check if game is over
        if game.state == "game_over":
            print("  Game Over!")
            break
        
        print()

    # Reset the game and run a few more steps
    print("Resetting game...")
    game.reset()
    print(f"After reset - Bird position: ({game.bird.x}, {game.bird.y})")
    print(f"After reset - Score: {game.score}")
    print(f"After reset - Game state: {game.state}")

    # Continue for a few more steps
    for step in range(5):
        print(f"Step {step + 1} after reset:")
        
        # Perform a flap
        game.flap()
        
        # Step the game forward
        game.step()
        
        # Print game state
        print(f"  Bird position: ({game.bird.x:.1f}, {game.bird.y:.1f})")
        print(f"  Bird velocity: {game.bird.vy:.1f}")
        print(f"  Score: {game.score}")
        print(f"  Game state: {game.state}")
        
        # Check if game is over
        if game.state == "game_over":
            print("  Game Over!")
            break
        
        print()


if __name__ == "__main__":
    main()