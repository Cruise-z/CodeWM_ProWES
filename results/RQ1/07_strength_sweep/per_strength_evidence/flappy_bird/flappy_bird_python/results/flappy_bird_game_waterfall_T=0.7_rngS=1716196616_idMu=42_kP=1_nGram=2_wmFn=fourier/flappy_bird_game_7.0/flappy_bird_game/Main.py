"""
Minimal headless demonstration of the Flappy Bird game.
This file serves as the runtime entry point and shows basic usage
of the flappy_bird_game package without any GUI or real-time input.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe


def main():
    """Run a minimal demonstration of the Flappy Bird game."""
    # Initialize game with standard dimensions and physics
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )

    # Add some pipes at fixed positions
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    game.add_pipe(x=500, width=50, gap_y=150, gap_size=150)
    game.add_pipe(x=700, width=50, gap_y=300, gap_size=150)

    print("Starting Flappy Bird simulation...")
    print(f"Initial score: {game.score}")
    print(f"Game state: {game.state}")

    # Run simulation for several steps
    for step in range(20):
        print(f"\nStep {step + 1}:")
        
        # Flap every other step to demonstrate jumping
        if step % 2 == 0:
            game.flap()
            print("  Bird flapped!")

        # Step the game forward
        game.step()
        
        # Print current game state
        bird = game.bird
        print(f"  Bird position: ({bird.x:.1f}, {bird.y:.1f})")
        print(f"  Bird velocity: {bird.vy:.1f}")
        print(f"  Score: {game.score}")
        print(f"  Game state: {game.state}")
        
        # Show pipe positions
        for i, pipe in enumerate(game.pipes):
            print(f"  Pipe {i}: x={pipe.x:.1f}, gap_y={pipe.gap_y:.1f}")
            
        # Break if game is over
        if game.state == "game_over":
            print("  GAME OVER!")
            break

    print("\nSimulation ended.")
    print(f"Final score: {game.score}")
    print(f"Final state: {game.state}")


if __name__ == "__main__":
    main()