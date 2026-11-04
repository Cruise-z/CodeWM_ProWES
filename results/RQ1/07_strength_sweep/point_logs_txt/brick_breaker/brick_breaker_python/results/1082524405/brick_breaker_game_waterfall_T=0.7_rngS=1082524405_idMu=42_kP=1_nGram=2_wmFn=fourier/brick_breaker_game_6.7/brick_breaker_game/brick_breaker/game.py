"""
Game lifecycle orchestration for the brick breaker game.

This module handles the main game loop, coordinating the movement of
entities, checking for collisions, and managing the game state.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    handle_ball_paddle_collision,
    handle_ball_brick_collision,
    handle_wall_collision
)
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game loop, updates game entities, handles
    collisions, and tracks the score and game state.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen
            screen_height: Height of the game screen
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize Pygame
        pygame.init()
        
        # Create the game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Initialize game entities
        self.ball = Ball(
            position=(screen_width // 2, screen_height // 2),
            velocity=(4, -4)
        )
        
        self.paddle = Paddle(
            position=(screen_width // 2 - 50, screen_height - 50)
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state
        self.running = False
        self.balls_lost = 0
        self.max_lives = 3

    def _create_bricks(self) -> None:
        """Create the brick layout for the game."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 50
        brick_offset_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                
                # Different colors for different rows
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                
                brick = Brick(
                    position=(x, y),
                    width=brick_width,
                    height=brick_height,
                    color=color
                )
                self.bricks.append(brick)

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, updating entities,
        checking for collisions, and rendering the game state.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle paddle input
            keys = pygame.key.get_pressed()
            direction = 0
            if keys[pygame.K_LEFT]:
                direction = -1
            elif keys[pygame.K_RIGHT]:
                direction = 1
                
            self.paddle.move(direction)
            
            # Keep paddle within screen bounds
            self.paddle.constrain_to_bounds(self.screen_width)
            
            # Move the ball
            self.ball.move()
            
            # Check wall collisions
            wall_collisions = handle_wall_collision(
                self.ball.rect, 
                self.screen_width, 
                self.screen_height
            )
            
            # Handle wall collisions
            if wall_collisions['left'] or wall_collisions['right']:
                self.ball.bounce(horizontal=True)
            if wall_collisions['top']:
                self.ball.bounce(vertical=True)
            if wall_collisions['bottom']:
                # Ball lost
                self.balls_lost += 1
                if self.balls_lost >= self.max_lives:
                    self.running = False
                else:
                    # Reset ball position
                    self.ball = Ball(
                        position=(self.screen_width // 2, self.screen_height // 2),
                        velocity=(4, -4)
                    )
            
            # Check paddle collision
            if handle_ball_paddle_collision(self.ball.rect, self.paddle.rect):
                self.ball.bounce(vertical=True)
            
            # Check brick collisions
            for brick in self.bricks:
                if not brick.destroyed:
                    if handle_ball_brick_collision(self.ball.rect, brick.rect):
                        brick.destroy()
                        self.ball.bounce(vertical=True)
                        break  # Only one collision per frame
                        
            # Update score
            self.score.update(self.bricks)
            
            # Check win condition
            if self.score.is_win():
                self.running = False
            
            # Draw everything
            self.screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(
                self.screen, 
                self.ball.color, 
                (int(self.ball.position[0]), int(self.ball.position[1])), 
                self.ball.radius
            )
            
            # Draw paddle
            pygame.draw.rect(
                self.screen, 
                self.paddle.color, 
                self.paddle.rect
            )
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.destroyed:
                    pygame.draw.rect(
                        self.screen, 
                        brick.color, 
                        brick.rect
                    )
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.current_score}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
            
            # Draw lives
            lives_text = font.render(f"Lives: {self.max_lives - self.balls_lost}", True, (255, 255, 255))
            self.screen.blit(lives_text, (10, 50))
            
            # Update display
            pygame.display.flip()
            
            # Control frame rate
            self.clock.tick(60)
        
        # Clean up
        pygame.quit()