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
    # Initialize game with standard dimensions
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )

    # Add some pipes at fixed positions
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    game.add_pipe(x=500, width=50, gap_y=200, gap_size=150)
    game.add_pipe(x=700, width=50, gap_y=300, gap_size=150)

    print("Starting Flappy Bird simulation...")
    print(f"Initial score: {game.score}")
    print(f"Game state: {game.state}")

    # Run simulation for several steps
    for step in range(20):
        print(f"\nStep {step + 1}:")
        
        # Check if game is over
        if game.state == "game_over":
            print("Game Over!")
            break
        
        # Show current bird position
        bird = game.bird
        print(f"Bird position: ({bird.x:.1f}, {bird.y:.1f}), velocity: {bird.vy:.1f}")
        
        # Show pipe positions
        for i, pipe in enumerate(game.pipes):
            print(f"Pipe {i}: x={pipe.x:.1f}, gap_y={pipe.gap_y:.1f}")
        
        # Perform one step
        game.step()
        
        # Show updated score
        print(f"Score: {game.score}")
        print(f"State: {game.state}")

    # Reset game and run again
    print("\nResetting game...")
    game.reset()
    
    print(f"After reset - Score: {game.score}, State: {game.state}")
    
    # Show initial bird position
    bird = game.bird
    print(f"Initial bird position: ({bird.x:.1f}, {bird.y:.1f})")
    
    # Flap once
    print("Bird flaps...")
    game.flap()
    
    # Show position after flap
    print(f"After flap - Bird position: ({bird.x:.1f}, {bird.y:.1f}), velocity: {bird.vy:.1f}")


if __name__ == "__main__":
    main()