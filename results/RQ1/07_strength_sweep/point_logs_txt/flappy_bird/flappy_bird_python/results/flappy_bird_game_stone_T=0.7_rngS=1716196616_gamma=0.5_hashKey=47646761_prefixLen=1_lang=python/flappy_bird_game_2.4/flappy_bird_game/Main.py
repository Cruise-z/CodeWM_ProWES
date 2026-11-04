"""
A minimal headless demonstration of the Flappy Bird game.
This file provides a runtime entrypoint that showcases the deterministic
game mechanics without GUI or real-time input.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe


def main():
    """Run a minimal demonstration of the Flappy Bird game."""
    # Initialize game with standard parameters
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add some pipes at deterministic positions
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    game.add_pipe(x=500, width=50, gap_y=300, gap_size=150)
    game.add_pipe(x=700, width=50, gap_y=200, gap_size=150)
    
    print("Starting Flappy Bird demonstration...")
    print(f"Initial state: {game.get_state()}")
    
    # Simulate a few steps
    for step in range(10):
        print(f"\nStep {step + 1}:")
        
        # Occasionally flap to demonstrate bird movement
        if step == 3:
            game.flap()
            print("  Bird flapped!")
        
        # Step the game forward
        game.step()
        
        # Print current game state
        state = game.get_state()
        print(f"  Bird position: ({game.bird.x:.1f}, {game.bird.y:.1f})")
        print(f"  Bird velocity: {game.bird.vy:.1f}")
        print(f"  Score: {state['score']}")
        print(f"  Game state: {state['state']}")
        
        # Check if game is over
        if state["state"] == "game_over":
            print("  Game Over!")
            break
    
    # Reset and show final score
    game.reset()
    print(f"\nAfter reset - Final score: {game.score}")


if __name__ == "__main__":
    main()