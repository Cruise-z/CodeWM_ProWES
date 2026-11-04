"""
Minimal headless demonstration of the Flappy Bird game.
This file provides a simple runtime entrypoint that showcases
the deterministic game mechanics without GUI or real-time input.
"""

from flappy_bird_game import Game


def main():
    """Run a simple demonstration of the Flappy Bird game."""
    # Initialize game with standard dimensions and physics
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add some pipes at deterministic positions
    game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    game.add_pipe(x=350, width=50, gap_y=300, gap_size=150)
    
    print("Starting Flappy Bird simulation...")
    print(f"Initial state: {game.get_state()}")
    
    # Simulate a few steps
    for step in range(10):
        game.step()
        state = game.get_state()
        print(f"Step {step + 1}: Score={state['score']}, State={state['state']}")
        
        # Check if game is over
        if state['state'] == 'game_over':
            print("Game Over!")
            break
    
    # Reset and run another sequence
    game.reset()
    print("\nAfter reset:")
    print(f"Reset state: {game.get_state()}")
    
    # Perform a flap action
    game.flap()
    game.step()
    state = game.get_state()
    print(f"After flap and step: Score={state['score']}, State={state['state']}")


if __name__ == "__main__":
    main()