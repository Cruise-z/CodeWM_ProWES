"""
Game lifecycle orchestration for the brick breaker game.

This module handles the main game loop, coordinating the behavior of
the ball, paddle, bricks, and score tracking.
"""

import pygame
from typing import List, Tuple
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import (
    check_collision,
    handle_ball_paddle_collision,
    handle_ball_brick_collision,
    handle_wall_collision
)
from brick_breaker.score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game loop, updates game entities, and handles
    the overall game state including collisions and scoring.
    """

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
        
        # Create game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2 - 50, screen_height - 50)
        
        # Create bricks - 10 rows of 8 bricks
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (8 * (brick_width + brick_padding) - brick_padding)) // 2
        start_y = 50
        
        for row in range(10):
            for col in range(8):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                color = (
                    255 if row % 2 == 0 else 0,
                    0 if row % 3 == 0 else 255,
                    0 if row % 2 != 0 else 255
                )
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Initialize score tracking
        self.score = Score()
        self.score.set_max_bricks(len(self.bricks))
        
        # Game state
        self.running = False
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game and enters the main loop where
        all game updates and rendering occur.
        """
        self.running = True
        clock = pygame.time.Clock()
        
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
                
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Control the frame rate
            clock.tick(60)
            
        pygame.quit()
        
    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles the logic for moving entities, checking
        collisions, and updating the score.
        """
        # Move the ball
        self.ball.move()
        
        # Check wall collisions
        horizontal_bounce, vertical_bounce = handle_wall_collision(
            self.ball.rect, self.screen_width, self.screen_height
        )
        
        if horizontal_bounce:
            self.ball.bounce(horizontal=True)
        if vertical_bounce:
            # Check if player lost
            if self.ball.rect.bottom >= self.screen_height:
                self.running = False
            else:
                self.ball.bounce(vertical=True)
        
        # Check paddle collision
        if handle_ball_paddle_collision(self.ball.rect, self.paddle.rect):
            # Adjust ball's vertical velocity to make it go upward
            self.ball.speed_y = -abs(self.ball.speed_y)
            
        # Check brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed():
                if handle_ball_brick_collision(self.ball.rect, brick.rect):
                    brick.destroy()
                    self.ball.bounce(vertical=True)
                    break  # Only process one collision per frame
        
        # Update score
        self.score.update(self.bricks)
        
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        
        This method clears the screen and draws all game entities.
        """
        # Clear the screen
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            int(self.ball.radius)
        )
        
        # Draw the paddle
        pygame.draw.rect(
            self.screen,
            (0, 255, 0),
            self.paddle.rect
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()