"""Game orchestration module for the brick breaker game."""

import pygame
from typing import List, Optional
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
        brick_start_x = (screen_width - (10 * (brick_width + brick_padding))) // 2
        brick_start_y = 50
        
        colors = [
            (255, 0, 0),   # Red
            (255, 165, 0), # Orange
            (255, 255, 0), # Yellow
            (0, 255, 0),   # Green
            (0, 0, 255),   # Blue
        ]
        
        for row in range(5):
            for col in range(10):
                x = brick_start_x + col * (brick_width + brick_padding)
                y = brick_start_y + row * (brick_height + brick_padding)
                color = colors[row]
                self._bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        self._score = Score()
        self._running = False

    @property
    def ball(self) -> Ball:
        """Get the ball entity."""
        return self._ball

    @property
    def paddle(self) -> Paddle:
        """Get the paddle entity."""
        return self._paddle

    @property
    def bricks(self) -> List[Brick]:
        """Get the list of bricks."""
        return self._bricks

    @property
    def score(self) -> Score:
        """Get the score tracker."""
        return self._score

    def _handle_input(self) -> None:
        """Handle keyboard input for paddle movement."""
        keys = pygame.key.get_pressed()
        direction = 0
        if keys[pygame.K_LEFT]:
            direction = -1
        elif keys[pygame.K_RIGHT]:
            direction = 1
        self._paddle.move(direction)

    def _update_game_state(self) -> None:
        """Update the game state including ball movement and collision detection."""
        # Move the ball
        self._ball.move()
        
        # Handle collisions with walls
        if self._ball.x - self._ball.radius <= 0 or self._ball.x + self._ball.radius >= self._screen_width:
            self._ball.bounce(horizontal=True)
        if self._ball.y - self._ball.radius <= 0:
            self._ball.bounce(vertical=True)
        
        # Handle collision with paddle
        if detect_collision(self._ball, self._paddle):
            resolve_ball_paddle_collision(self._ball, self._paddle)
        
        # Handle collisions with bricks
        for brick in self._bricks:
            if detect_brick_collision(self._ball, brick):
                resolve_ball_brick_collision(self._ball, brick)
                break  # Only collide with one brick at a time
        
        # Update score
        self._score.update(self._bricks)

    def _check_game_end_conditions(self) -> bool:
        """Check if the game has ended (win or loss).
        
        Returns:
            True if the game has ended, False otherwise.
        """
        # Check win condition
        if self._score.check_win_condition(self._bricks):
            return True
        
        # Check loss condition - game over when ball hits bottom
        if self._ball.y + self._ball.radius >= self._screen_height:
            return True
        
        return False

    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            str: A success message indicating the game has finished.
        """
        pygame.init()
        screen = pygame.display.set_mode((self._screen_width, self._screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        self._running = True
        
        while self._running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._running = False
            
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Check if game has ended
            if self._check_game_end_conditions():
                self._running = False
            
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
        
        pygame.quit()
        return "Game finished successfully"