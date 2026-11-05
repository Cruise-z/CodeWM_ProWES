"""
A minimal headless demonstration of the Flappy Bird game.
This file serves as the runtime entrypoint and shows basic game flow
without any GUI or real-time input.
"""

from flappy_bird_game import Game


def main():
    """Run a simple deterministic demo of the Flappy Bird game."""
    # Create a game instance
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add some pipes deterministically
    game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    game.add_pipe(x=350, width=50, gap_y=300, gap_size=150)
    
    print("Starting Flappy Bird simulation...")
    print(f"Initial state: {game.get_state()}")
    
    # Simulate a few steps
    for step in range(10):
        # Flap the bird occasionally to demonstrate control
        if step == 3:
            game.flap()
        
        # Step the game forward
        game.step()
        
        # Print current state
        state = game.get_state()
        print(f"Step {step}: {state}")
        
        # Break if game is over
        if state['game_over']:
            print("Game Over!")
            break
    
    # Reset and run another simulation
    game.reset()
    print("\nAfter reset:")
    print(f"Reset state: {game.get_state()}")
    
    # Run a longer sequence
    for step in range(20):
        game.step()
        state = game.get_state()
        print(f"Step {step}: {state}")


if __name__ == "__main__":
    main()