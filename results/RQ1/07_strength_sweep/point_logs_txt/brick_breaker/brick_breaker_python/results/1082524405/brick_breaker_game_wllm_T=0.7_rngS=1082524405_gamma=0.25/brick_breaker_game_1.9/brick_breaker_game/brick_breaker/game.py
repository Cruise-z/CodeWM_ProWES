"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates game entities,
and handles the overall game state and flow.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    check_bricks_collision,
    handle_wall_collision,
    handle_collision_response
)
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, coordinates all game entities,
    and controls the main game loop.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2 - 40, screen_height - 30)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Create initial bricks
        self._create_bricks()
        
    def _create_bricks(self) -> None:
        """Create the initial set of bricks at the top of the screen."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 60
        brick_height = 20
        brick_padding = 5
        start_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
                
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method continuously updates the game state, handles user input,
        checks for collisions, and renders the game until the game ends.
        """
        # Game loop would typically involve pygame event handling
        # For this implementation, we'll simulate the core logic
        
        # In a real implementation, this would contain:
        # - Event polling (keyboard input, quit events)
        # - Game state updates (ball movement, paddle movement)
        # - Collision detection and response
        # - Rendering calls
        # - Win/loss condition checks
        
        # Since we're focusing on core logic, we'll just show how the components work together
        
        # Example of what would happen in a real game loop:
        # while not self._check_game_over():
        #     self._handle_events()
        #     self._update_game_state()
        #     self._render()
        
        pass  # Implementation would be in a full pygame integration
        
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles movement, collision detection, and game logic.
        """
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        handle_wall_collision(self.ball, self.screen_width, self.screen_height)
        
        # Check collision with paddle
        if check_collision(self.ball, self.paddle):
            handle_collision_response(self.ball, self.paddle)
            
        # Check collision with bricks
        collided_brick = check_bricks_collision(self.ball, self.bricks)
        if collided_brick:
            collided_brick.destroy()
            handle_collision_response(self.ball, collided_brick)
            self.score.update(10)  # Add points for destroying a brick
            
    def _check_game_over(self) -> bool:
        """
        Check if the game has ended (win or lose condition).
        
        Returns:
            True if the game is over, False otherwise
        """
        # Check win condition: all bricks destroyed
        if self.score.is_win(self.bricks):
            return True
            
        # Check lose condition: ball fell below screen
        if self.score.is_loss(self.ball.y, self.screen_height):
            return True
            
        return False