"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, manages game entities,
and handles the overall game state and flow.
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
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, updates game entities, handles
    collisions, and tracks the game state including score and win/loss conditions.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width (int): Width of the game screen, defaults to 800
            screen_height (int): Height of the game screen, defaults to 600
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2 - 40, screen_height - 30)
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (10 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Game state
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        self.running = True
        self.clock = pygame.time.Clock()
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles event processing, updates game state,
        and renders the game screen until the game ends.
        """
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle input for paddle movement
            keys = pygame.key.get_pressed()
            direction = 0
            if keys[pygame.K_LEFT]:
                direction = -1
            elif keys[pygame.K_RIGHT]:
                direction = 1
                
            self.paddle.move(direction)
            
            # Keep paddle within screen bounds
            if self.paddle.x < 0:
                self.paddle.x = 0
            elif self.paddle.x + self.paddle.width > self.screen_width:
                self.paddle.x = self.screen_width - self.paddle.width
                
            # Update ball position
            self.ball.move()
            
            # Handle wall collisions
            if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
                self.ball.bounce(horizontal=True)
            if self.ball.y - self.ball.radius <= 0:
                self.ball.bounce(vertical=True)
                
            # Handle paddle collision
            ball_rect = self.ball.get_rect()
            paddle_rect = self.paddle.get_rect()
            
            if check_collision(ball_rect, paddle_rect):
                horizontal_bounce, vertical_bounce = handle_ball_paddle_collision(ball_rect, paddle_rect)
                self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
                
            # Handle brick collisions
            for brick in self.bricks:
                if not brick.destroyed:
                    brick_rect = brick.get_rect()
                    if check_collision(ball_rect, brick_rect):
                        brick.destroy()
                        horizontal_bounce, vertical_bounce = handle_ball_brick_collision(ball_rect, brick_rect)
                        self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
                        break  # Only process one collision per frame
                        
            # Update score
            self.score.update(self.bricks)
            
            # Check win condition
            if self.score.is_win():
                print("Congratulations! You won!")
                self.running = False
                
            # Check if ball fell below paddle (simple loss condition)
            if self.ball.y > self.screen_height:
                print("Game Over! You lost.")
                self.running = False
                
            # Draw everything
            self.screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(
                self.screen,
                (255, 255, 255),
                (int(self.ball.x), int(self.ball.y)),
                int(self.ball.radius)
            )
            
            # Draw paddle
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),
                (int(self.paddle.x), int(self.paddle.y), int(self.paddle.width), int(self.paddle.height))
            )
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.destroyed:
                    pygame.draw.rect(
                        self.screen,
                        (255, 0, 0),
                        (int(brick.x), int(brick.y), int(brick.width), int(brick.height))
                    )
                    
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            self.clock.tick(60)
            
        # Quit Pygame
        pygame.quit()