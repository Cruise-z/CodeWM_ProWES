"""
Minimal headless demonstration of the Flappy Bird game.
This file serves as the runtime entry point and provides a basic
demonstration of the deterministic game mechanics without GUI or real-time input.
"""

from flappy_bird_game import Game


def main():
    """Run a simple headless demonstration of the Flappy Bird game."""
    # Create a game instance with standard parameters
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add some pipes deterministically
    game.add_pipe(x=200, width=50, gap_y=200, gap_size=150)
    game.add_pipe(x=350, width=50, gap_y=300, gap_size=150)
    
    print("Starting Flappy Bird simulation...")
    print(f"Initial state: {game.get_state()}")
    
    # Run a few steps to demonstrate the game mechanics
    for step in range(10):
        # Occasionally flap to show bird movement
        if step % 3 == 0:
            game.flap()
        
        game.step()
        state = game.get_state()
        print(f"Step {step}: {state}")
        
        # Stop if game is over
        if state['game_over']:
            print("Game Over!")
            break
    
    # Reset and run another sequence
    game.reset()
    print("\nAfter reset:")
    print(f"Reset state: {game.get_state()}")
    
    # Run a few more steps
    for step in range(5):
        game.step()
        state = game.get_state()
        print(f"Step {step}: {state}")


if __name__ == "__main__":
    main()