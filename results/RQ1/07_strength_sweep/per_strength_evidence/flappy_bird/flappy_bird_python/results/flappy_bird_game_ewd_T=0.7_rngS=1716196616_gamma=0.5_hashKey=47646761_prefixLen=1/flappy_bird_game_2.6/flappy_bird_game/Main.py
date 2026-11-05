"""
A minimal headless demonstration of the Flappy Bird game.
This file provides a runtime entrypoint that showcases the deterministic
game mechanics without GUI or real-time input.
"""

from flappy_bird_game import Game


def main():
    """Run a minimal demonstration of the Flappy Bird game."""
    # Initialize game with standard dimensions
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add some pipes deterministically
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    game.add_pipe(x=500, width=50, gap_y=300, gap_size=150)
    
    print("Starting Flappy Bird demonstration...")
    print(f"Initial state: {game.get_state()}")
    
    # Simulate a few steps
    for step in range(10):
        # Occasionally flap to demonstrate bird movement
        if step == 3:
            game.flap()
        
        game.step()
        state = game.get_state()
        print(f"Step {step}: {state}")
        
        # Break if game is over
        if state['game_over']:
            print("Game Over!")
            break
    
    # Reset and show final score
    game.reset()
    print("After reset:", game.get_state())


if __name__ == "__main__":
    main()