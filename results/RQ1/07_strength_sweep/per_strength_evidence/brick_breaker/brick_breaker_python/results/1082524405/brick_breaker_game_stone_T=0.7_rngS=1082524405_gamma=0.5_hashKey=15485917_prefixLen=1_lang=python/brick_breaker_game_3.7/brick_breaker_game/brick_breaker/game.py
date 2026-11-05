"""
Game orchestration module for the brick breaker game.

This module coordinates the game lifecycle, including initialization,
main game loop, and cleanup. It manages the ball, paddle, bricks, and score.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game state, including the ball, paddle, bricks,
    and score. It controls the main game loop and handles game events.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen size.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.running = False
        
        # Initialize game components
        self.ball = Ball(400, 300, 5, 5)
        self.paddle = Paddle(360, 550, 80, 10)
        
        # Create bricks - 10 rows of 8 bricks
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (8 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(10):
            for col in range(8):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))

    def _handle_collisions(self) -> None:
        """
        Handle all collision detections and responses.
        
        This method checks for collisions between the ball and other game objects
        and applies appropriate responses.
        """
        # Check collision with paddle
        handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Check collision with bricks
        for brick in self.bricks:
            if handle_ball_brick_collision(self.ball, brick):
                self.score.increment_bricks_destroyed()
                self.score.update(10)

    def _check_win_condition(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return self.score.is_win()

    def _check_loss_condition(self) -> bool:
        """
        Check if the player has lost the game.
        
        Returns:
            True if ball has fallen below the paddle, False otherwise
        """
        # Loss condition: ball falls below the paddle
        return self.ball.y > self.screen_height

    def _draw(self, screen: pygame.Surface) -> None:
        """
        Draw all game elements on the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        # Clear screen
        screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(screen, (255, 255, 255), (int(self.ball.x), int(self.ball.y)), self.ball.radius)
        
        # Draw paddle
        pygame.draw.rect(screen, (0, 255, 0), self.paddle.get_rect())
        
        # Draw bricks
        for brick in self.bricks:
            if brick.alive:
                pygame.draw.rect(screen, brick.color, brick.get_rect())

        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.points}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))

    def _should_exit(self) -> bool:
        """
        Determine if the game should exit.
        
        Returns:
            True if game should exit, False otherwise
        """
        return not self.running

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes pygame, sets up the display, and runs the
        main game loop until the game exits.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        clock = pygame.time.Clock()
        
        self.running = True
        
        while not self._should_exit():
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Get keyboard input
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
            
            # Update game state
            self.ball.move()
            self._handle_collisions()
            
            # Check win/lose conditions
            if self._check_win_condition():
                print("Congratulations! You won!")
                self.running = False
            elif self._check_loss_condition():
                print("Game Over! You lost.")
                self.running = False
            
            # Draw everything
            self._draw(screen)
            pygame.display.flip()
            clock.tick(60)
        
        pygame.quit()