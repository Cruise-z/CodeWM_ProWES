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
        Initialize the game with default screen dimensions.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize Pygame
        pygame.init()
        
        # Create the game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks - 10 rows of 8 bricks
        self.bricks: List[Brick] = []
        brick_width = 60
        brick_height = 20
        brick_padding = 5
        start_x = brick_padding
        start_y = 50
        
        for row in range(10):
            for col in range(8):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Game state
        self.score = Score()
        self.balls_left = 3
        self.running = True

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game execution, handling events, updating
        game state, and rendering the screen.
        """
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle continuous key presses for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
            
            # Keep paddle within screen bounds
            self.paddle.clamp_to_bounds(self.screen_width)
            
            # Move the ball
            self.ball.move()
            
            # Handle collisions
            self._handle_collisions()
            
            # Check if ball is out of bounds (game over condition)
            if self.ball.rect.bottom >= self.screen_height:
                self.balls_left -= 1
                if self.balls_left <= 0:
                    self.running = False
                else:
                    # Reset ball position
                    self.ball = Ball(self.screen_width // 2, self.screen_height // 2)
            
            # Draw everything
            self._draw()
            
            # Control frame rate
            self.clock.tick(60)
        
        # Quit Pygame when game ends
        pygame.quit()

    def _handle_collisions(self) -> None:
        """
        Handle all collision detections and responses.
        
        This method checks for collisions between the ball and other game entities
        and applies appropriate responses.
        """
        # Wall collisions
        hit_left_or_right, hit_top_or_bottom = handle_ball_wall_collision(
            self.ball.rect, 
            self.screen_width, 
            self.screen_height
        )
        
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
            if not brick.exists:
                continue
                
            collision_type = handle_ball_brick_collision(self.ball.rect, brick.rect)
            if collision_type:
                brick.destroy()
                bricks_to_remove.append(brick)
                self.score.update(10)
                
                # Bounce based on collision type
                if collision_type == 'horizontal':
                    self.ball.bounce(horizontal=True)
                elif collision_type == 'vertical':
                    self.ball.bounce(vertical=True)
        
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            if brick in self.bricks:
                self.bricks.remove(brick)
        
        # Check win condition
        if self.score.is_game_won(len([b for b in self.bricks if not b.exists]), len(self.bricks)):
            self.running = False

    def _draw(self) -> None:
        """
        Draw all game elements to the screen.
        
        This method clears the screen and renders the ball, paddle, bricks,
        and score information.
        """
        # Clear screen
        self.screen.fill((0, 0, 0))
        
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
            (0, 255, 0), 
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
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw balls left
        balls_text = font.render(f"Balls: {self.balls_left}", True, (255, 255, 255))
        self.screen.blit(balls_text, (10, 50))
        
        # Update display
        pygame.display.flip()