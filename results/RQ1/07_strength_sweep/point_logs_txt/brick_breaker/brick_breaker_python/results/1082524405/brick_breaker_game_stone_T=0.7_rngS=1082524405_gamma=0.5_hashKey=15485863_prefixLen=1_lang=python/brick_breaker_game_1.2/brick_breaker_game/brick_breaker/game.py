"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, initializes game components,
and coordinates the interaction between game entities.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision, handle_wall_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker game lifecycle.
    
    This class handles game initialization, main loop execution,
    and coordination between game entities.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width (int): Width of the game screen (default: 800)
            screen_height (int): Height of the game screen (default: 600)
        """
        # Initialize pygame
        pygame.init()
        
        # Set up the display
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Create game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle = Paddle(
            x=screen_width // 2,
            y=screen_height - 50
        )
        
        # Create bricks - 8 rows, 10 columns
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 50
        brick_offset_y = 50
        
        for row in range(8):
            for col in range(10):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), 
                         (0, 255, 0), (0, 0, 255), (75, 0, 130)]
                color = colors[row % len(colors)]
                
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Initialize score tracking
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Game state
        self.running = False
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game flow, handles events, updates game state,
        and renders the game screen.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Get pressed keys for continuous movement
            keys = pygame.key.get_pressed()
            direction = 0
            if keys[pygame.K_LEFT]:
                direction = -1
            elif keys[pygame.K_RIGHT]:
                direction = 1
                
            # Move paddle
            self.paddle.move(direction)
            self.paddle.keep_in_bounds(self.screen_width)
            
            # Move ball
            self.ball.move()
            
            # Handle collisions
            # Wall collisions
            handle_wall_collision(self.ball, self.screen_width, self.screen_height)
            
            # Ball-paddle collision
            if check_collision(self.ball, self.paddle):
                handle_ball_paddle_collision(self.ball, self.paddle)
            
            # Ball-brick collisions
            for brick in self.bricks[:]:  # Create a copy to safely modify during iteration
                if not brick.is_destroyed() and check_collision(self.ball, brick):
                    handle_ball_brick_collision(self.ball, brick)
                    self.score.update()
                    break  # Only process one collision per frame
            
            # Check win condition
            if self.score.is_win():
                print("Congratulations! You won!")
                self.running = False
            
            # Draw everything
            self.screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw paddle
            pygame.draw.rect(self.screen, (255, 255, 255), self.paddle.rect)
            
            # Draw ball
            pygame.draw.circle(self.screen, (255, 255, 255), 
                             (int(self.ball.rect.centerx), int(self.ball.rect.centery)), 
                             self.ball.radius)
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.is_destroyed():
                    pygame.draw.rect(self.screen, brick.color, brick.rect)
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            self.clock.tick(60)
        
        # Clean up
        pygame.quit()