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
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                self.bricks.append(Brick(x, y, brick_width, brick_height))
                
    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Ball and wall collisions
        ball_rect = self.ball.get_rect()
        
        # Left and right wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
            
        # Top wall collision
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            
        # Bottom wall (lose condition)
        if self.ball.y + self.ball.radius >= self.screen_height:
            # Reset ball position
            self.ball.x = self.screen_width / 2
            self.ball.y = self.screen_height / 2
            self.ball.dx = 5.0
            self.ball.dy = -5.0
            
        # Ball and paddle collision
        paddle_rect = self.paddle.get_rect()
        if check_collision(ball_rect, paddle_rect):
            collision_dir = get_collision_direction(ball_rect, paddle_rect)
            self.ball.bounce(collision_dir)
            
        # Ball and brick collisions
        for brick in self.bricks:
            if not brick.destroyed:
                brick_rect = brick.get_rect()
                if check_collision(ball_rect, brick_rect):
                    collision_dir = get_collision_direction(ball_rect, brick_rect)
                    self.ball.bounce(collision_dir)
                    brick.destroy()
                    break  # Only handle one collision per frame
                    
    def _update_game_state(self) -> None:
        """Update the game state including score and win/lose conditions."""
        # Update score based on destroyed bricks
        self.score.update(self.bricks)
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, updating entities
        and handling game logic until the game ends.
        """
        # Simple game loop - in a real implementation this would
        # integrate with pygame or similar framework
        running = True
        
        while running:
            # Update game entities
            self.ball.move()
            self._handle_collisions()
            self._update_game_state()
            
            # Check win/lose conditions
            if self.score.is_win():
                print("Congratulations! You won!")
                running = False
            elif self.score.is_lose():
                print("Game Over! You lost.")
                running = False
                
            # In a real implementation, this would include
            # rendering, input handling, and frame rate control
            # For now, we'll just simulate a basic loop
            break  # Simplified for this exercise