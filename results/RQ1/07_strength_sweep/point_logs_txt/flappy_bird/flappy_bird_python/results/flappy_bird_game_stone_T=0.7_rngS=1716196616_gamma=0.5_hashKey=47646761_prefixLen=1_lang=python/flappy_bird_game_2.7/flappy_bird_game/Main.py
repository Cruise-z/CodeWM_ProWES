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
    
    print("Starting Flappy Bird simulation...")
    print(f"Initial state: {game.get_state()}")
    
    # Simulate a few steps
    for step in range(10):
        # Perform a flap action every other step to demonstrate bird movement
        if step % 2 == 0:
            game.flap()
        
        # Step the game forward
        game.step()
        
        # Print current state
        state = game.get_state()
        print(f"Step {step}: Score={state['score']}, State={state['state']}")
        
        # Break early if game is over
        if state["state"] == "game_over":
            print("Game Over!")
            break
    
    print("Final state:", game.get_state())
    print("Simulation complete.")


if __name__ == "__main__":
    main()