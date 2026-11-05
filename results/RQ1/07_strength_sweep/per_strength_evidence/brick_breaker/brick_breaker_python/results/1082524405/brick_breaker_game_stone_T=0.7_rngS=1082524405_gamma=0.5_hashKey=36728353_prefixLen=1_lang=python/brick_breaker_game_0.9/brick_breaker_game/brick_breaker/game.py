"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, initializes game components,
and coordinates the interaction between game entities.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    handle_ball_paddle_collision,
    handle_ball_wall_collision,
    handle_ball_brick_collision
)
from .score import Score


class Game:
    """Orchestrates the brick breaker game lifecycle and interactions."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Game settings
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.lives = 3
        self.running = True
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 60
        brick_height = 20
        brick_padding = 5
        start_x = brick_padding
        start_y = 50
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score
        self.score = Score()
        
        # Initialize pygame
        pygame.init()
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles events, updates game state, and renders the game.
        """
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle input for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
            
            # Keep paddle within bounds
            self.paddle.clamp_to_bounds(self.screen_width)
            
            # Move ball
            self.ball.move()
            
            # Handle wall collisions
            left_collision, right_collision, top_collision = handle_ball_wall_collision(
                self.ball.rect, self.screen_width, self.screen_height
            )
            
            if left_collision or right_collision:
                self.ball.bounce(horizontal=True)
            if top_collision:
                self.ball.bounce(vertical=True)
            
            # Handle paddle collision
            horizontal_bounce, vertical_bounce = handle_ball_paddle_collision(
                self.ball.rect, self.paddle.rect
            )
            if horizontal_bounce or vertical_bounce:
                self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
            
            # Handle brick collisions
            bricks_to_remove = []
            for brick in self.bricks:
                if brick.exists and handle_ball_brick_collision(self.ball.rect, brick.rect):
                    brick.destroy()
                    bricks_to_remove.append(brick)
                    self.score.update(10)
            
            # Remove destroyed bricks
            for brick in bricks_to_remove:
                self.bricks.remove(brick)
            
            # Check if ball fell below paddle (lose life)
            if self.ball.y > self.screen_height:
                self.lives -= 1
                if self.lives <= 0:
                    self.running = False
                else:
                    # Reset ball position
                    self.ball = Ball(self.screen_width // 2, self.screen_height // 2)
            
            # Check win condition
            if self.score.is_win(len(self.bricks), len(self.bricks) - len([b for b in self.bricks if b.exists])):
                self.running = False
            
            # Render everything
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
                self.paddle.rect
            )
            
            # Draw bricks
            for brick in self.bricks:
                if brick.exists:
                    pygame.draw.rect(
                        self.screen,
                        (255, 0, 0),
                        brick.rect
                    )
            
            # Draw score and lives
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
            self.screen.blit(lives_text, (10, 50))
            
            pygame.display.flip()
            self.clock.tick(60)  # Cap at 60 FPS
        
        # Game over screen
        self.screen.fill((0, 0, 0))
        font = pygame.font.Font(None, 72)
        if self.score.is_win(len(self.bricks), len(self.bricks) - len([b for b in self.bricks if b.exists])):
            game_over_text = font.render("You Win!", True, (0, 255, 0))
        else:
            game_over_text = font.render("Game Over", True, (255, 0, 0))
        self.screen.blit(game_over_text, (self.screen_width//2 - 150, self.screen_height//2 - 50))
        pygame.display.flip()
        
        # Wait a bit before closing
        pygame.time.wait(3000)
        pygame.quit()