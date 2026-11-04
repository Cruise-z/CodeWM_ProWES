"""
Game lifecycle orchestration for the brick breaker game.

This module coordinates the game's main execution loop, managing
the ball, paddle, bricks, and score systems.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """
    Manages the overall game state and execution flow.
    
    This class orchestrates the game components, handles the main game loop,
    and manages interactions between game entities.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks - 8 rows, 10 columns
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (10 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(8):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), 
                         (0, 255, 0), (0, 0, 255), (75, 0, 130)]
                color = colors[row % len(colors)]
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Score system
        self.score = Score()
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game flow, handles events, updates game state,
        and renders the screen.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle input
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left')
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right')
                
            # Keep paddle in bounds
            self.paddle.keep_in_bounds(self.screen_width)
            
            # Move the ball
            self.ball.move()
            
            # Ball collision with walls
            if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
                self.ball.bounce('horizontal')
            if self.ball.rect.top <= 0:
                self.ball.bounce('vertical')
                
            # Ball collision with paddle
            if check_collision(self.ball, self.paddle):
                handle_ball_paddle_collision(self.ball, self.paddle)
                
            # Ball collision with bricks
            for brick in self.bricks[:]:  # Create a copy to safely modify during iteration
                if not brick.is_destroyed() and check_collision(self.ball, brick):
                    handle_ball_brick_collision(self.ball, brick)
                    self.score.update(10)
                    
            # Check if ball went below screen (lose life)
            if self.ball.rect.top > self.screen_height:
                self.score.lose_life()
                # Reset ball position
                self.ball = Ball(self.screen_width // 2, self.screen_height // 2)
                
            # Check win/lose conditions
            bricks_destroyed = sum(1 for brick in self.bricks if brick.is_destroyed())
            if self.score.has_won(bricks_destroyed, len(self.bricks)):
                print("Congratulations! You won!")
                self.running = False
            elif self.score.has_lost():
                print("Game Over! You lost all your lives.")
                self.running = False
                
            # Draw everything
            self.screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(self.screen, (255, 255, 255), 
                             self.ball.get_position(), self.ball.radius)
            
            # Draw paddle
            pygame.draw.rect(self.screen, (255, 255, 255), self.paddle.rect)
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.is_destroyed():
                    pygame.draw.rect(self.screen, brick.color, brick.rect)
                    
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
            lives_text = font.render(f"Lives: {self.score.get_lives()}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
            self.screen.blit(lives_text, (10, 50))
            
            # Update display
            pygame.display.flip()
            
            # Cap the frame rate
            self.clock.tick(60)
            
        # Quit pygame
        pygame.quit()
        
    def get_game_state(self) -> dict:
        """
        Get current game state information.
        
        Returns:
            Dictionary containing current game state details
        """
        return {
            "ball_position": self.ball.get_position(),
            "paddle_position": self.paddle.get_position(),
            "bricks_destroyed": sum(1 for brick in self.bricks if brick.is_destroyed()),
            "total_bricks": len(self.bricks),
            "score": self.score.get_score(),
            "lives": self.score.get_lives()
        }