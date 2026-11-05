"""Game orchestration module for the Brick Breaker game."""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    handle_ball_paddle_collision,
    handle_ball_brick_collision,
    handle_wall_collisions
)
from .score import Score


class Game:
    """Orchestrates the Brick Breaker game lifecycle and interactions."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.ball: Optional[Ball] = None
        self.paddle: Optional[Paddle] = None
        self.bricks: List[Brick] = []
        self.score: Optional[Score] = None
        self.running = False

    def setup_game(self) -> None:
        """Initialize game objects and set up the playing field."""
        # Initialize game objects
        self.ball = Ball(
            x=self.screen_width // 2,
            y=self.screen_height - 50,
            radius=10,
            speed_x=5.0,
            speed_y=-5.0
        )
        
        self.paddle = Paddle(
            x=self.screen_width // 2,
            y=self.screen_height - 20,
            width=80,
            height=10,
            speed=8
        )
        
        # Create bricks (5 rows, 10 columns)
        self.bricks = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = brick_padding
        start_y = 50
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                color = (255, 0, 0) if row % 2 == 0 else (0, 255, 0)
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        self.score = Score()

    def run(self) -> None:
        """Run the main game loop."""
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        self.setup_game()
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle input
            keys = pygame.key.get_pressed()
            direction = 0
            if keys[pygame.K_LEFT]:
                direction = -1
            elif keys[pygame.K_RIGHT]:
                direction = 1
            
            # Update game state
            if self.paddle:
                self.paddle.move(direction)
                self.paddle.keep_in_bounds(self.screen_width)
            
            if self.ball:
                self.ball.move()
                
                # Handle collisions
                handle_wall_collisions(self.ball, self.screen_width, self.screen_height)
                
                # Handle paddle collision
                if self.paddle:
                    handle_ball_paddle_collision(self.ball, self.paddle)
                
                # Handle brick collisions
                for brick in self.bricks:
                    if handle_ball_brick_collision(self.ball, brick):
                        self.score.update()
                
                # Check win condition
                if self.score and self.score.is_win(len(self.bricks)):
                    print("You Win!")
                    self.running = False
                
                # Check lose condition
                if self.ball and self.score:
                    ball_y = self.ball.get_position()[1]
                    if self.score.is_loss(ball_y, self.screen_height):
                        print("Game Over!")
                        self.running = False
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw paddle
            if self.paddle:
                pygame.draw.rect(screen, (255, 255, 255), self.paddle.rect)
            
            # Draw ball
            if self.ball:
                pygame.draw.circle(screen, (255, 255, 255), 
                                 self.ball.get_position(), self.ball.radius)
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.is_destroyed():
                    pygame.draw.rect(screen, brick.color, brick.rect)
            
            # Draw score
            if self.score:
                font = pygame.font.Font(None, 36)
                score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
                screen.blit(score_text, (10, 10))
            
            pygame.display.flip()
            clock.tick(60)  # 60 FPS
        
        pygame.quit()