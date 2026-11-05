"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, coordinates the game entities,
and handles the overall game state and flow.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_wall_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """Main game class that orchestrates the brick breaker game lifecycle."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        self._initialize_bricks()
        self.running = False

    def _initialize_bricks(self) -> None:
        """Initialize the bricks in a grid pattern."""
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
        
        Initializes pygame, sets up the display, and runs the game until 
        the user closes the window or the game ends.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        self.running = True
        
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
            
            # Keep paddle within bounds
            self.paddle.clamp_to_bounds(self.screen_width)
            
            # Move the ball
            self.ball.move()
            
            # Handle collisions
            self._handle_collisions()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(screen, (255, 255, 255), (int(self.ball.x), int(self.ball.y)), self.ball.radius)
            
            # Draw paddle
            pygame.draw.rect(screen, (255, 255, 255), self.paddle.rect)
            
            # Draw bricks
            for brick in self.bricks:
                if brick.exists:
                    pygame.draw.rect(screen, (255, 0, 0), brick.rect)
            
            # Update display
            pygame.display.flip()
            clock.tick(60)  # 60 FPS
        
        pygame.quit()

    def _handle_collisions(self) -> None:
        """Handle all collision scenarios in the game."""
        # Wall collisions
        hit_left_or_right, hit_top_or_bottom = handle_ball_wall_collision(
            self.ball.rect, self.screen_width, self.screen_height
        )
        
        if hit_left_or_right or hit_top_or_bottom:
            # Handle loss condition (ball hits bottom)
            if hit_top_or_bottom and self.ball.rect.bottom >= self.screen_height:
                self.running = False
                return
            
            # Reverse appropriate direction
            if hit_left_or_right:
                self.ball.bounce(horizontal=True)
            if hit_top_or_bottom:
                self.ball.bounce(vertical=True)
        
        # Paddle collision
        paddle_collision = handle_ball_paddle_collision(self.ball.rect, self.paddle.rect)
        if paddle_collision:
            self.ball.bounce(vertical=True)
        
        # Brick collisions
        bricks_to_remove = []
        for brick in self.bricks:
            if brick.exists:
                collision_type = handle_ball_brick_collision(self.ball.rect, brick.rect)
                if collision_type:
                    brick.destroy()
                    bricks_to_remove.append(brick)
                    self.score.update(10)
                    self.ball.bounce(
                        horizontal=(collision_type == 'horizontal'),
                        vertical=(collision_type == 'vertical')
                    )
        
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            if brick in self.bricks:
                self.bricks.remove(brick)
        
        # Check win condition
        if self.score.is_win(len([b for b in self.bricks if not b.exists]), len(self.bricks)):
            self.running = False