"""
Game lifecycle orchestration for the brick breaker game.

This module handles the main game loop, coordinating the behavior of
the ball, paddle, bricks, and score tracking.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    handle_ball_paddle_collision,
    handle_ball_brick_collision,
    handle_wall_collision
)
from .score import Score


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
        start_x = (screen_width - (8 * (brick_width + brick_padding))) // 2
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
        
        # Game state
        self.running = False
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state and enters the main loop
        where all game updates and rendering occur.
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
        Update all game entities and check for collisions.
        
        This method handles the core game logic including:
        - Moving the ball
        - Checking collisions with walls, paddle, and bricks
        - Updating the score
        - Checking win/loss conditions
        """
        # Move the ball
        self.ball.move()
        
        # Check wall collisions
        horizontal_collision, vertical_collision = handle_wall_collision(
            self.ball.rect, self.screen_width, self.screen_height
        )
        
        # Handle ball-wall collisions
        if horizontal_collision:
            self.ball.bounce(horizontal=True)
        if vertical_collision:
            # Check if ball went below the paddle (lose condition)
            if self.ball.rect.bottom >= self.screen_height:
                self.score.set_game_lost()
                self.running = False
            else:
                self.ball.bounce(vertical=True)
                
        # Check ball-paddle collision
        if handle_ball_paddle_collision(self.ball.rect, self.paddle.rect):
            self.ball.bounce(vertical=True)
            
        # Check ball-brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed():
                if handle_ball_brick_collision(self.ball.rect, brick.rect):
                    brick.destroy()
                    self.ball.bounce(vertical=True)
                    self.score.update(10)
                    
        # Check if all bricks are destroyed (win condition)
        if all(brick.is_destroyed() for brick in self.bricks):
            self.score.set_game_won()
            self.running = False
            
    def _render(self) -> None:
        """
        Render all game elements to the screen.
        
        This method clears the screen and draws all active game entities
        including the ball, paddle, bricks, and score display.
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
            (255, 255, 255),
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
        
        # Draw game over message if needed
        if self.score.is_game_won():
            game_over_text = font.render("You Win!", True, (0, 255, 0))
            text_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(game_over_text, text_rect)
        elif self.score.is_game_lost():
            game_over_text = font.render("Game Over!", True, (255, 0, 0))
            text_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(game_over_text, text_rect)
            
        # Update the display
        pygame.display.flip()