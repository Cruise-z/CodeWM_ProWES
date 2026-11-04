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
    
    print("Starting Flappy Bird simulation...")
    print(f"Initial state: {game.get_state()}")
    
    # Run a few steps to show the game dynamics
    for step in range(10):
        # Occasionally flap to demonstrate bird movement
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
    
    # Demonstrate a longer sequence
    for step in range(20):
        if step == 5:
            game.flap()
        elif step == 12:
            game.flap()
            
        game.step()
        state = game.get_state()
        print(f"Step {step}: Score={state['score']}, Bird Y={state['bird_y']:.1f}")
        
        if state['completed']:
            print("Game Completed!")
            break


if __name__ == "__main__":
    main()