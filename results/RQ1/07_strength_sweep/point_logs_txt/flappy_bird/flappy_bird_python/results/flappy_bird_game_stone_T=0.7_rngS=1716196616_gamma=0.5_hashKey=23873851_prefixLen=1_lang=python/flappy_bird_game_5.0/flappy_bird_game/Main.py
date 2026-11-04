"""
Minimal headless demonstration of the Flappy Bird game.
This file serves as the runtime entrypoint and shows deterministic behavior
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
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    game.add_pipe(x=500, width=60, gap_y=300, gap_size=150)
    game.add_pipe(x=700, width=60, gap_y=200, gap_size=150)
    
    print("Starting Flappy Bird simulation...")
    print(f"Initial state: {game.get_state()}")
    
    # Simulate several steps
    for step in range(20):
        # Occasionally flap to demonstrate the effect
        if step == 5:
            game.flap()
        elif step == 10:
            game.flap()
            
        game.step()
        state = game.get_state()
        print(f"Step {step}: {state}")
        
        # Stop if game is over
        if state['game_over']:
            print("Game Over!")
            break
    
    # Reset and run another simulation
    print("\nResetting game...")
    game.reset()
    print(f"After reset: {game.get_state()}")
    
    # Run a few more steps
    for step in range(5):
        game.step()
        print(f"Step {step + 20}: {game.get_state()}")


if __name__ == "__main__":
    main()