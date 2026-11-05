"""
Game lifecycle orchestration for the brick breaker game.

This module defines the main Game class that coordinates the game's lifecycle,
managing the ball, paddle, bricks, and score systems.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .score import Score
from .collision import check_collision, handle_ball_collision


class Game:
    """
    Main game class that orchestrates the brick breaker game lifecycle.
    
    This class manages the game state, including the ball, paddle, bricks,
    and score tracking. It handles the game loop and updates all game entities.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width (int): Width of the game screen (default: 800)
            screen_height (int): Height of the game screen (default: 600)
        """
        # Initialize pygame
        pygame.init()
        
        # Game window setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle = Paddle(
            x=screen_width // 2,
            y=screen_height - 50
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Score tracking
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state
        self.running = False
        
    def _create_bricks(self) -> None:
        """
        Create the initial set of bricks for the game.
        
        This method generates a grid of bricks at the top of the screen.
        """
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        start_x = (self.screen_width - (cols * (brick_width + brick_padding) - brick_padding)) // 2
        start_y = 50
        
        colors = [
            (255, 0, 0),    # Red
            (255, 165, 0),  # Orange
            (255, 255, 0),  # Yellow
            (0, 255, 0),    # Green
            (0, 0, 255)     # Blue
        ]
        
        for row in range(rows):
            color = colors[row % len(colors)]
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game's main loop, processing events,
        updating game state, and rendering the game screen.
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
            
            # Update ball position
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
                if not brick.destroyed and check_collision(self.ball, brick):
                    brick.destroy()
                    handle_ball_collision(self.ball, brick)
                    break  # Only handle one collision per frame
            
            # Update score
            self.score.update(self.bricks)
            
            # Check for win condition
            if self.score.is_win():
                print("Congratulations! You won!")
                self.running = False
            
            # Check for loss condition
            if self.score.is_loss(self.ball.y, self.screen_height):
                print("Game Over! You lost.")
                self.running = False
            
            # Draw everything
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
                if not brick.destroyed:
                    pygame.draw.rect(
                        self.screen,
                        brick.color,
                        brick.rect
                    )
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            clock.tick(60)
        
        # Quit pygame
        pygame.quit()