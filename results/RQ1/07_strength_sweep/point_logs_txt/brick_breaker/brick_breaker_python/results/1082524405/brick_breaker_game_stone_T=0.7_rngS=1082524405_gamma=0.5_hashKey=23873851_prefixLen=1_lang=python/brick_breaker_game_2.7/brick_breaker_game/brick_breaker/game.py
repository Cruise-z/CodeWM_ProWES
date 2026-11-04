"""Game orchestration module for the Brick Breaker game."""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    handle_ball_paddle_collision,
    handle_ball_brick_collision
)
from .score import Score


class Game:
    """Orchestrates the main game loop and manages game entities."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen
            screen_height: Height of the game screen
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize Pygame
        pygame.init()
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()
        
        # Create game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        self.paddle = Paddle(
            x=screen_width // 2 - 40,
            y=screen_height - 30
        )
        
        # Create bricks (simple grid layout)
        self.bricks: List[Brick] = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 30
        brick_offset_y = 60
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                brick_x = brick_offset_x + col * (brick_width + brick_padding)
                brick_y = brick_offset_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(
                    x=brick_x,
                    y=brick_y,
                    width=brick_width,
                    height=brick_height
                ))
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.lives = 3
        self.running = True
        self.won = False
        self.lost = False

    def run(self) -> None:
        """Main game loop."""
        while self.running and not self.won and not self.lost:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Get pressed keys for continuous movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
            
            # Update game state
            self.update()
            
            # Render everything
            self.render()
            
            # Cap the frame rate
            self.clock.tick(60)
        
        # Clean up
        pygame.quit()

    def update(self) -> None:
        """Update game state including positions and collisions."""
        # Move the ball
        self.ball.move()
        
        # Ball collision with walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
        
        # Ball collision with paddle
        if check_collision(
            (self.ball.x - self.ball.radius, self.ball.y - self.ball.radius, 
             self.ball.radius * 2, self.ball.radius * 2),
            (self.paddle.x, self.paddle.y, self.paddle.width, self.paddle.height)
        ):
            bounce_direction = handle_ball_paddle_collision(
                (self.ball.x - self.ball.radius, self.ball.y - self.ball.radius, 
                 self.ball.radius * 2, self.ball.radius * 2),
                (self.paddle.x, self.paddle.y, self.paddle.width, self.paddle.height)
            )
            self.ball.bounce(bounce_direction)
        
        # Ball collision with bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                if check_collision(
                    (self.ball.x - self.ball.radius, self.ball.y - self.ball.radius, 
                     self.ball.radius * 2, self.ball.radius * 2),
                    (brick.x, brick.y, brick.width, brick.height)
                ):
                    brick.destroy()
                    bounce_direction = handle_ball_brick_collision(
                        (self.ball.x - self.ball.radius, self.ball.y - self.ball.radius, 
                         self.ball.radius * 2, self.ball.radius * 2),
                        (brick.x, brick.y, brick.width, brick.height)
                    )
                    self.ball.bounce(bounce_direction)
                    self.score.update()
        
        # Check if ball is out of bounds (lose a life)
        if self.ball.y > self.screen_height:
            self.lives -= 1
            if self.lives <= 0:
                self.lost = True
            else:
                # Reset ball position
                self.ball = Ball(
                    x=self.screen_width // 2,
                    y=self.screen_height // 2
                )
        
        # Check win condition
        if self.score.is_win(len(self.bricks)):
            self.won = True
        
        # Check lose condition
        if self.lives <= 0:
            self.lost = True

    def render(self) -> None:
        """Render all game objects to the screen."""
        # Fill background
        self.screen.fill((0, 0, 0))
        
        # Draw paddle
        pygame.draw.rect(
            self.screen, 
            (255, 255, 255), 
            (self.paddle.x, self.paddle.y, self.paddle.width, self.paddle.height)
        )
        
        # Draw ball
        pygame.draw.circle(
            self.screen, 
            (255, 255, 255), 
            (int(self.ball.x), int(self.ball.y)), 
            int(self.ball.radius)
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    self.screen, 
                    brick.color, 
                    (brick.x, brick.y, brick.width, brick.height)
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Draw win/lose messages
        if self.won:
            win_text = font.render("You Win!", True, (0, 255, 0))
            text_rect = win_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(win_text, text_rect)
        elif self.lost:
            lose_text = font.render("Game Over", True, (255, 0, 0))
            text_rect = lose_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(lose_text, text_rect)
        
        # Update display
        pygame.display.flip()