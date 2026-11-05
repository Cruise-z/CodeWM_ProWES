"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializing game components
and coordinating their interactions during gameplay.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_brick_collision, handle_ball_paddle_collision
from .score import Score


class Game:
    """Orchestrates the main game loop and manages game state."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with screen dimensions and default game objects.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Game objects
        self.ball: Ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle: Paddle = Paddle(
            x=screen_width // 2 - 50,
            y=screen_height - 50
        )
        
        # Create bricks in a grid pattern
        self.bricks: List[Brick] = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 50
        brick_offset_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Game state
        self.score: Score = Score()
        self.lives: int = 3
        self.running: bool = False
        
        # Pygame initialization (this would normally be done elsewhere but we're keeping it here for completeness)
        pygame.init()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game's execution flow including:
        - Event handling
        - Game object updates
        - Collision detection
        - Rendering (in a full implementation)
        """
        self.running = True
        
        # In a full implementation, this would initialize pygame display and clock
        # For now, we'll just simulate the game loop
        
        while self.running:
            # Handle events (would be done via pygame.event.get() in real implementation)
            # For simplicity in this context, we'll skip actual event processing
            
            # Update game objects
            self._update_game_objects()
            
            # Check collisions
            self._check_collisions()
            
            # Check game end conditions
            if self.score.is_game_won(len(self.bricks)):
                print("Congratulations! You won!")
                self.running = False
            elif self.score.is_game_lost(self.lives):
                print("Game Over! You lost!")
                self.running = False
                
            # In a full implementation, this would be replaced with actual pygame rendering
            # and clock.tick() for frame rate control

    def _update_game_objects(self) -> None:
        """
        Update the positions and states of all game objects.
        """
        # Move the ball
        self.ball.move()
        
        # Move the paddle (would be controlled by input in real implementation)
        # For demo purposes, let's move it slightly
        if self.paddle.rect.x < 0:
            self.paddle.rect.x = 0
        elif self.paddle.rect.x > self.screen_width - self.paddle.width:
            self.paddle.rect.x = self.screen_width - self.paddle.width

    def _check_collisions(self) -> None:
        """
        Check for collisions between game objects and handle responses.
        """
        # Ball and wall collisions
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.rect.top <= 0:
            self.ball.bounce('vertical')
        # Ball falls below paddle - lose a life
        if self.ball.rect.bottom >= self.screen_height:
            self.lives -= 1
            # Reset ball position
            self.ball.rect.x = self.screen_width // 2
            self.ball.rect.y = self.screen_height // 2
            self.ball.speed_x = 5.0
            self.ball.speed_y = -5.0

        # Ball and paddle collision
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)

        # Ball and brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                self.score.update()
                break  # Only process first collision per frame for performance