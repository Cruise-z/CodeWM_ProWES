"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, managing the ball, paddle,
bricks, and score systems throughout the game lifecycle.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, including the ball, paddle,
    bricks, and score, and controls the main game loop.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize a new Game instance.
        
        Args:
            screen_width (int): Width of the game screen (default: 800)
            screen_height (int): Height of the game screen (default: 600)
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
        start_x = brick_padding
        start_y = 50
        
        colors = [
            (255, 0, 0),    # Red
            (255, 165, 0),  # Orange
            (255, 255, 0),  # Yellow
            (0, 255, 0),    # Green
            (0, 0, 255),    # Blue
            (75, 0, 130),   # Indigo
            (238, 130, 238), # Violet
            (255, 192, 203)  # Pink
        ]
        
        for row in range(8):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                color = colors[row % len(colors)]
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Game state
        self.score = Score()
        self.running = False
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game's execution cycle including
        input processing, game state updates, and rendering.
        """
        self.running = True
        clock = pygame.time.Clock()
        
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
                
            # Keep paddle in bounds
            self.paddle.keep_in_bounds(self.screen_width)
            
            # Move ball
            self.ball.move()
            
            # Check for wall collisions
            if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
                self.ball.bounce(horizontal=True)
            if self.ball.rect.top <= 0:
                self.ball.bounce(vertical=True)
                
            # Check for paddle collision
            if check_collision(self.ball, self.paddle):
                handle_ball_collision(self.ball, self.paddle)
                
            # Check for brick collisions
            for brick in self.bricks:
                if not brick.is_destroyed() and check_collision(self.ball, brick):
                    brick.destroy()
                    handle_ball_collision(self.ball, brick)
                    break  # Only handle one collision per frame
                    
            # Update score
            self.score.update(self.bricks)
            
            # Check win condition
            if self.score.is_win(self.bricks):
                print("Congratulations! You won!")
                self.running = False
                
            # Draw everything
            self.screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(
                self.screen,
                (255, 255, 255),
                self.ball.get_center(),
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
                if not brick.is_destroyed():
                    pygame.draw.rect(
                        self.screen,
                        brick.color,
                        brick.rect
                    )
                    
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
            
            pygame.display.flip()
            clock.tick(60)  # 60 FPS
            
        pygame.quit()