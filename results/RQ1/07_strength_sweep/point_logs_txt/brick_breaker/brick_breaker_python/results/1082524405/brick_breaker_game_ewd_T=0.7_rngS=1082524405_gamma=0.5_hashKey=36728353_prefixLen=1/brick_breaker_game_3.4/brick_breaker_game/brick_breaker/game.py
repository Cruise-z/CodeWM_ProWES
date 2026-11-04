"""Game orchestration module for the brick breaker game."""

from typing import List, Tuple
import pygame
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import (
    detect_collision,
    detect_brick_collision,
    resolve_ball_paddle_collision,
    resolve_ball_brick_collision
)
from brick_breaker.score import Score


class Game:
    """Orchestrates the game lifecycle and manages game entities."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen (default is 800).
            screen_height: Height of the game screen (default is 600).
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        
        # Initialize game entities
        self._ball = Ball(400, 300, 5, -5)
        self._paddle = Paddle(360, 550, 80, 10)
        
        # Create bricks (5 rows, 10 columns)
        self._bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (10 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        colors = [
            (255, 0, 0),   # Red
            (255, 165, 0), # Orange
            (255, 255, 0), # Yellow
            (0, 255, 0),   # Green
            (0, 0, 255),   # Blue
        ]
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                color = colors[row]
                self._bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Initialize score manager
        self._score = Score()
        self._score.set_total_bricks(len(self._bricks))
        
        # Game state
        self._running = False
        
    @property
    def ball(self) -> Ball:
        """Get the ball object."""
        return self._ball
        
    @property
    def paddle(self) -> Paddle:
        """Get the paddle object."""
        return self._paddle
        
    @property
    def bricks(self) -> List[Brick]:
        """Get the list of bricks."""
        return self._bricks
        
    @property
    def score(self) -> Score:
        """Get the score manager."""
        return self._score
        
    def _handle_events(self) -> None:
        """Handle pygame events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._running = False
                
    def _update_game_state(self) -> None:
        """Update the game state including ball movement and collision detection."""
        # Move the ball
        self._ball.move()
        
        # Handle wall collisions
        if self._ball.x - self._ball.radius <= 0 or self._ball.x + self._ball.radius >= self._screen_width:
            self._ball.bounce(horizontal=True)
            
        if self._ball.y - self._ball.radius <= 0:
            self._ball.bounce(vertical=True)
            
        # Handle paddle collision
        if detect_collision(self._ball, self._paddle):
            resolve_ball_paddle_collision(self._ball, self._paddle)
            
        # Handle brick collisions
        for brick in self._bricks:
            if not brick.is_destroyed and detect_brick_collision(self._ball, brick):
                resolve_ball_brick_collision(self._ball, brick)
                self._score.increment_destroyed_bricks()
                self._score.update(10)
                break  # Only process one collision per frame
                
        # Check for game over conditions
        if self._ball.y > self._screen_height:
            # Game over condition - ball went below paddle
            # For simplicity, we'll just stop the game
            self._running = False
            
    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            str: A success message when the game finishes.
        """
        pygame.init()
        screen = pygame.display.set_mode((self._screen_width, self._screen_height))
        clock = pygame.time.Clock()
        pygame.display.set_caption("Brick Breaker")
        
        self._running = True
        
        while self._running:
            self._handle_events()
            self._update_game_state()
            
            # Drawing
            screen.fill((0, 0, 0))
            
            # Draw ball
            pygame.draw.circle(
                screen, 
                (255, 255, 255), 
                (int(self._ball.x), int(self._ball.y)), 
                self._ball.radius
            )
            
            # Draw paddle
            pygame.draw.rect(
                screen, 
                (255, 255, 255), 
                pygame.Rect(
                    int(self._paddle.x), 
                    int(self._paddle.y), 
                    int(self._paddle.width), 
                    int(self._paddle.height)
                )
            )
            
            # Draw bricks
            for brick in self._bricks:
                if not brick.is_destroyed:
                    pygame.draw.rect(
                        screen, 
                        brick.color, 
                        pygame.Rect(
                            int(brick.x), 
                            int(brick.y), 
                            int(brick.width), 
                            int(brick.height)
                        )
                    )
            
            # Update display
            pygame.display.flip()
            clock.tick(60)
            
            # Check for win condition
            if self._score.is_win():
                self._running = False
                
        pygame.quit()
        return "Game finished successfully"