"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates game entities,
and handles the overall game state and flow.
"""

import pygame
from typing import List
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    detect_ball_bricks_collisions,
    detect_ball_paddle_collision,
    handle_wall_collisions
)
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game lifecycle.
    
    This class manages the game entities, handles game logic, and controls
    the main game loop.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width (int): Width of the game screen (default: 800).
            screen_height (int): Height of the game screen (default: 600).
        """
        # Initialize pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle = Paddle(
            x=screen_width // 2 - 50,
            y=screen_height - 50
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Score tracking
        self.score = Score()
        
        # Game state
        self.running = False

    def _create_bricks(self) -> None:
        """
        Create the initial set of bricks for the game.
        
        Creates a grid of red bricks at the top of the screen.
        """
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                
                brick = Brick(
                    x=x,
                    y=y,
                    width=brick_width,
                    height=brick_height,
                    color=(255, 0, 0)
                )
                
                self.bricks.append(brick)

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
            
            # Get pressed keys for continuous input
            keys = pygame.key.get_pressed()
            
            # Move paddle based on key presses
            if keys[pygame.K_LEFT]:
                self.paddle.move('left')
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right')
            
            # Keep paddle within screen bounds
            self.paddle.keep_in_bounds(self.screen_width)
            
            # Move ball
            self.ball.move()
            
            # Handle wall collisions
            handle_wall_collisions(
                self.ball,
                self.screen_width,
                self.screen_height
            )
            
            # Check for paddle collision
            if detect_ball_paddle_collision(self.ball, self.paddle):
                # Simple bounce off paddle
                self.ball.bounce('vertical')
                # Adjust ball position to prevent sticking
                if self.ball.speed_y > 0:
                    self.ball.rect.bottom = self.paddle.rect.top
            
            # Check for brick collisions
            collided_bricks = detect_ball_bricks_collisions(self.ball, self.bricks)
            
            # Destroy collided bricks and update score
            for brick in collided_bricks:
                brick.destroy()
                self.ball.bounce('vertical')
            
            # Update score based on destroyed bricks
            self.score.update(self.bricks)
            
            # Check win condition
            if self.score.is_win(len(self.bricks)):
                print("You Win!")
                self.running = False
            
            # Check lose condition
            if self.ball.rect.bottom >= self.screen_height:
                self.score.lose_life()
                if self.score.is_game_over():
                    print("Game Over!")
                    self.running = False
                else:
                    # Reset ball position
                    self.ball = Ball(
                        x=self.screen_width // 2,
                        y=self.screen_height // 2
                    )
            
            # Draw everything
            self.screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(
                self.screen,
                (255, 255, 255),
                (self.ball.rect.centerx, self.ball.rect.centery),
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
                if not brick.destroyed:
                    pygame.draw.rect(
                        self.screen,
                        brick.color,
                        brick.rect
                    )
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.score}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
            
            # Draw lives
            lives_text = font.render(f"Lives: {self.score.lives}", True, (255, 255, 255))
            self.screen.blit(lives_text, (10, 50))
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            self.clock.tick(60)
        
        # Quit pygame when game ends
        pygame.quit()