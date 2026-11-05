"""
A minimal headless demonstration of the Flappy Bird game.
This file provides a runtime entrypoint that showcases the deterministic
game mechanics without GUI or real-time input.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe


def main():
    """Run a simple deterministic simulation of the Flappy Bird game."""
    # Initialize game with standard parameters
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add some pipes at deterministic positions
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    game.add_pipe(x=500, width=60, gap_y=150, gap_size=150)
    game.add_pipe(x=700, width=60, gap_y=250, gap_size=150)
    
    print("Starting Flappy Bird simulation...")
    print(f"Initial state: {game.get_state()}")
    
    # Simulate several steps
    for step in range(20):
        # Occasionally flap to demonstrate bird movement
        if step % 5 == 0:
            game.flap()
        
        game.step()
        state = game.get_state()
        
        print(f"Step {step}: Score={state['score']}, State={state['state']}")
        
        # Break early if game is over
        if state['state'] == 'game_over':
            print("Game Over!")
            break
    
    print("Final state:", game.get_state())
    
    # Reset and run another short simulation
    game.reset()
    print("\nAfter reset:")
    print(f"Initial state: {game.get_state()}")
    
    # Take a few steps
    for step in range(10):
        game.step()
        state = game.get_state()
        print(f"Step {step}: Score={state['score']}, State={state['state']}")


if __name__ == "__main__":
    main()