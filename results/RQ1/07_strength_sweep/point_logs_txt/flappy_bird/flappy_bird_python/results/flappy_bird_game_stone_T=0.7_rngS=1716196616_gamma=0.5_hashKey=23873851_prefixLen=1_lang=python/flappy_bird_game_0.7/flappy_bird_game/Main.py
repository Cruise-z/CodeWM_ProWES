"""
Minimal headless demonstration of the Flappy Bird game.
This file serves as the runtime entrypoint and shows basic game flow
without any GUI or real-time input.
"""

from flappy_bird_game.game import Game


def main():
    """Run a simple deterministic game simulation."""
    # Initialize game with standard parameters
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add some pipes at fixed positions for deterministic behavior
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    game.add_pipe(x=500, width=50, gap_y=300, gap_size=150)
    game.add_pipe(x=700, width=50, gap_y=200, gap_size=150)
    
    print("Starting Flappy Bird simulation...")
    print(f"Initial state: {game.get_state()}")
    
    # Run a few steps to demonstrate the game flow
    for step in range(10):
        print(f"\nStep {step + 1}:")
        
        # Occasionally flap to show bird movement
        if step % 3 == 0:
            game.flap()
            print("  Bird flapped!")
        
        # Step the game forward
        game.step()
        state = game.get_state()
        print(f"  State: {state}")
        
        # Check if game is over
        if state['game_over']:
            print("  Game Over!")
            break
    
    print("\nFinal state:", game.get_state())
    print("Simulation complete.")


if __name__ == "__main__":
    main()