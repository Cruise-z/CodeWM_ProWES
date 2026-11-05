"""
Minimal headless demonstration of the Flappy Bird game.
This file provides a simple runtime entrypoint that creates a game,
adds pipes, and runs a few steps to show deterministic behavior.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe


def main():
    """Run a minimal demonstration of the Flappy Bird game."""
    # Create game with standard parameters
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add some pipes at deterministic positions
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    game.add_pipe(x=500, width=60, gap_y=300, gap_size=150)
    game.add_pipe(x=700, width=60, gap_y=200, gap_size=150)
    
    print("Starting Flappy Bird demonstration...")
    print(f"Initial state: {game.get_state()}")
    
    # Run a few steps
    for step in range(10):
        print(f"\nStep {step + 1}:")
        
        # Simulate a flap every other step
        if step % 2 == 0:
            game.flap()
            print("  Bird flapped")
        
        game.step()
        state = game.get_state()
        print(f"  Bird position: ({game.bird.x:.1f}, {game.bird.y:.1f})")
        print(f"  Bird velocity: {game.bird.vy:.1f}")
        print(f"  Score: {state['score']}")
        print(f"  Game state: {state['state']}")
        
        # Stop if game is over
        if state['state'] == 'game_over':
            print("  Game over!")
            break
    
    print("\nFinal state:", game.get_state())


if __name__ == "__main__":
    main()