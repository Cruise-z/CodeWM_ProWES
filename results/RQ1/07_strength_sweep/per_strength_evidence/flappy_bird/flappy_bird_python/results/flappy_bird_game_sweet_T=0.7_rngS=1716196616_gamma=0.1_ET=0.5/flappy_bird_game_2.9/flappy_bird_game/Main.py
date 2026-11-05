"""
A minimal headless demonstration of the Flappy Bird game.
This file serves as the runtime entrypoint and shows basic game flow
without any GUI or real-time input.
"""

from flappy_bird_game import Game


def main():
    # Create a game instance
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add some pipes deterministically
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    game.add_pipe(x=500, width=50, gap_y=300, gap_size=150)
    game.add_pipe(x=700, width=50, gap_y=200, gap_size=150)
    
    print("Starting Flappy Bird simulation...")
    print(f"Initial state: {game.get_state()}")
    
    # Run a few steps
    for step in range(10):
        # Occasionally flap to demonstrate the action
        if step % 3 == 0:
            game.flap()
        
        game.step()
        state = game.get_state()
        print(f"Step {step}: {state}")
        
        # Break early if game is over
        if state['game_over']:
            print("Game Over!")
            break
    
    # Reset and run again
    game.reset()
    print("\nAfter reset:")
    print(f"Reset state: {game.get_state()}")
    
    # Run a few more steps after reset
    for step in range(5):
        game.step()
        state = game.get_state()
        print(f"After reset - Step {step}: {state}")


if __name__ == "__main__":
    main()