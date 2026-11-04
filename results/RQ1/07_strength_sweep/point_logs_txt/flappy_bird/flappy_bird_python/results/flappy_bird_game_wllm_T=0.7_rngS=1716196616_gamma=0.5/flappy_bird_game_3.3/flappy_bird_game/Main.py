"""
Minimal headless demonstration of the Flappy Bird game.
This file serves as the runtime entry point and shows basic game flow
without any GUI or real-time input.
"""

from flappy_bird_game import Game


def main():
    """Run a simple deterministic demo of the Flappy Bird game."""
    # Initialize game with standard dimensions and physics
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add some pipes at deterministic positions
    game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    game.add_pipe(x=400, width=50, gap_y=300, gap_size=150)
    game.add_pipe(x=600, width=50, gap_y=200, gap_size=150)
    
    # Run a few steps to show game progression
    print("Starting Flappy Bird simulation...")
    print(f"Initial state: {game.get_state()}")
    
    # Step through the game manually
    for step in range(10):
        # Occasionally flap to demonstrate bird movement
        if step % 3 == 0:
            game.flap()
        
        game.step()
        state = game.get_state()
        print(f"Step {step+1}: {state}")
        
        # Stop if game is over
        if state["game_over"]:
            print("Game Over!")
            break
    
    # Reset and run again to show determinism
    print("\nResetting and running again...")
    game.reset()
    print(f"After reset: {game.get_state()}")
    
    # Take a few more steps
    for step in range(5):
        if step % 2 == 0:
            game.flap()
        game.step()
        state = game.get_state()
        print(f"Step {step+1} after reset: {state}")


if __name__ == "__main__":
    main()