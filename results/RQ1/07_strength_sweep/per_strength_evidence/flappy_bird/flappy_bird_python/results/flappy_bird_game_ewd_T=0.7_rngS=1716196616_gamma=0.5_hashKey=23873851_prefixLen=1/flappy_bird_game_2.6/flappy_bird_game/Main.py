"""
Minimal headless demonstration of the Flappy Bird game logic.
This file serves as the runtime entrypoint and shows basic game state transitions
without any GUI or real-time input.
"""

from flappy_bird_game import Game


def main():
    """Run a simple headless demo of the Flappy Bird game."""
    # Initialize game with standard dimensions and physics
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add some pipes at fixed positions for deterministic behavior
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    game.add_pipe(x=500, width=60, gap_y=300, gap_size=150)
    
    print("Starting Flappy Bird simulation...")
    print(f"Initial state: {game.get_state()}")
    
    # Run a few steps to demonstrate gameplay
    for step in range(10):
        # Occasionally flap to demonstrate vertical movement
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
    
    # Continue simulation
    for step in range(5):
        game.step()
        state = game.get_state()
        print(f"Step {step}: {state}")


if __name__ == "__main__":
    main()