"""Game lifecycle orchestration for the brick breaker game."""

import pygame
from typing import List
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import (
    check_collision,
    handle_ball_paddle_collision,
    handle_ball_brick_collision
)
from brick_breaker.score import Score


class Game:
    """Orchestrates the game lifecycle including entities and rules."""

    def __init__(self) -> None:
        """Initialize the game with default entities and settings."""
        # Initialize pygame
        pygame.init()
        
        # Game constants
        self.screen_width = 800
        self.screen_height = 600
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()
        
        # Game entities
        self.ball = Ball(400, 300, 5, 5)
        self.paddle = Paddle(350, 550, 100, 20)
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Game state
        self.score = Score()
        self.lives = 3
        self.running = True
        self.won = False
        self.lost = False

    def _create_bricks(self) -> None:
        """Create the brick layout."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = 50
        start_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def run(self) -> None:
        """Run the main game loop."""
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle paddle input
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
            
            # Keep paddle within screen bounds
            if self.paddle.x < 0:
                self.paddle.x = 0
            if self.paddle.x + self.paddle.width > self.screen_width:
                self.paddle.x = self.screen_width - self.paddle.width
            
            # Move the ball
            self.ball.move()
            
            # Ball collision with walls
            if self.ball.x <= 0 or self.ball.x >= self.screen_width:
                self.ball.bounce(horizontal=True)
            if self.ball.y <= 0:
                self.ball.bounce(vertical=True)
            
            # Ball collision with paddle
            handle_ball_paddle_collision(self.ball, self.paddle)
            
            # Ball collision with bricks
            for brick in self.bricks[:]:  # Iterate over a copy
                handle_ball_brick_collision(self.ball, brick)
                if not brick.exists:
                    self.bricks.remove(brick)
                    self.score.update(10)
            
            # Check win condition
            if self.score.is_win(len([b for b in self.bricks if not b.exists]), len(self.bricks)):
                self.won = True
                self.running = False
            
            # Check lose condition
            if self.ball.y > self.screen_height:
                self.lives -= 1
                if self.lives <= 0:
                    self.lost = True
                    self.running = False
                else:
                    # Reset ball position
                    self.ball.x = 400
                    self.ball.y = 300
                    self.ball.dx = 5
                    self.ball.dy = 5
            
            # Draw everything
            self.screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(
                self.screen, 
                (255, 255, 255), 
                (int(self.ball.x), int(self.ball.y)), 
                self.ball.radius
            )
            
            # Draw paddle
            pygame.draw.rect(
                self.screen, 
                (255, 255, 255), 
                pygame.Rect(
                    int(self.paddle.x), 
                    int(self.paddle.y), 
                    int(self.paddle.width), 
                    int(self.paddle.height)
                )
            )
            
            # Draw bricks
            for brick in self.bricks:
                if brick.exists:
                    pygame.draw.rect(
                        self.screen, 
                        (255, 0, 0), 
                        pygame.Rect(
                            int(brick.x), 
                            int(brick.y), 
                            int(brick.width), 
                            int(brick.height)
                        )
                    )
            
            # Update display
            pygame.display.flip()
            self.clock.tick(60)  # 60 FPS
        
        # Clean up
        pygame.quit()