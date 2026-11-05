"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates game entities,
and handles the overall game state and flow.
"""

from typing import List, Tuple
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import check_collision, get_collision_direction
from brick_breaker.score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, updates game entities, handles
    collisions, and determines game state (win/lose).
    """

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width (float): Width of the game screen, defaults to 800.0
            screen_height (float): Height of the game screen, defaults to 600.0
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width / 2, screen_height / 2)
        self.paddle = Paddle(screen_width / 2 - 40, screen_height - 30)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Create initial bricks
        self._create_bricks()
        
    def _create_bricks(self) -> None:
        """Create the initial set of bricks for the game."""
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        rows = 5
        cols = 10
        
        # Calculate starting position to center the brick wall
        total_width = cols * (brick_width + brick_padding) - brick_padding
        start_x = (self.screen_width - total_width) / 2
        start_y = 50.0
        
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
                
    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Get rectangles for collision detection
        ball_rect = self.ball.get_rect()
        paddle_rect = self.paddle.get_rect()
        
        # Check collision with paddle
        if check_collision(ball_rect, paddle_rect):
            collision_dir = get_collision_direction(ball_rect, paddle_rect)
            self.ball.bounce(collision_dir)
            
        # Check collision with bricks
        for brick in self.bricks:
            if not brick.destroyed:
                brick_rect = brick.get_rect()
                if check_collision(ball_rect, brick_rect):
                    collision_dir = get_collision_direction(ball_rect, brick_rect)
                    self.ball.bounce(collision_dir)
                    brick.destroy()
                    break  # Only handle one collision per frame
                    
        # Check wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            
        # Check if ball is out of bounds (bottom of screen)
        if self.ball.y + self.ball.radius >= self.screen_height:
            # Reset ball position
            self.ball.x = self.screen_width / 2
            self.ball.y = self.screen_height / 2
            self.ball.dx = 5.0
            self.ball.dy = -5.0
            
    def _update_game_state(self) -> None:
        """Update game state including score and win/lose conditions."""
        # Update score based on destroyed bricks
        self.score.update(self.bricks)
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method continuously updates game state, handles input,
        processes collisions, and renders the game until the game ends.
        """
        # Simple game loop - in a real implementation this would be more complex
        # and likely integrated with pygame for actual rendering and input handling
        running = True
        
        while running:
            # In a full implementation, this would process events and handle input
            # For now, we'll just simulate the game flow
            
            # Update ball position
            self.ball.move()
            
            # Handle collisions
            self._handle_collisions()
            
            # Update game state
            self._update_game_state()
            
            # Check win/lose conditions
            if self.score.is_win():
                print("Congratulations! You won!")
                running = False
            elif self.score.is_lose():
                print("Game Over! You lost.")
                running = False
                
            # In a real implementation, this would render the game state
            # and handle frame rate control
            
            # For testing purposes, let's run just a few iterations
            # In a real game, this would continue until game over
            break  # Remove this line in a full implementation