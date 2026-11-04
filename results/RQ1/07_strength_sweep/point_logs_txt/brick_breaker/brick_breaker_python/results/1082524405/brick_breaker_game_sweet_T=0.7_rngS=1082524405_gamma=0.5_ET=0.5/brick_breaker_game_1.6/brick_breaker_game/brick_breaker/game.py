"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinating the ball, paddle,
bricks, and score systems to create a complete game experience.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """Main game class that orchestrates all game elements."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game components
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle = Paddle(
            x=screen_width // 2,
            y=screen_height - 50
        )
        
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
                    0 if row % 4 == 0 else 0
                )
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        self.score = Score()

    def run(self) -> None:
        """
        Run the main game loop.

        Initializes pygame, handles events, updates game state,
        and renders the game until the game is over.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        running = True
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
            
            # Update game state
            self._update()
            
            # Render everything
            self._render(screen)
            
            # Control game speed
            clock.tick(60)
        
        pygame.quit()
    
    def _update(self) -> None:
        """
        Update the game state for one frame.

        Handles ball movement, collision detection, and game logic.
        """
        # Move the ball
        self.ball.move()
        
        # Move the paddle (in a real game this would be controlled by input)
        # For simplicity in this implementation, we'll just move it left/right
        # In a full implementation, this would respond to keyboard input
        if self.ball.rect.centerx < self.paddle.rect.centerx:
            self.paddle.move('left')
        else:
            self.paddle.move('right')
        
        # Check collisions
        self._handle_collisions()
        
        # Check win/lose conditions
        self._check_game_conditions()
    
    def _handle_collisions(self) -> None:
        """
        Handle all collision responses in the game.

        Checks for collisions between the ball and bricks, and between
        the ball and the paddle.
        """
        # Ball and brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                self.score.update()
        
        # Ball and paddle collision
        if self.ball.rect.colliderect(self.paddle.rect):
            # Simple bounce based on where the ball hits the paddle
            # Calculate relative position of ball on paddle (between -1 and 1)
            relative_x = (self.ball.rect.centerx - self.paddle.rect.centerx) / (self.paddle.width / 2)
            # Adjust bounce angle based on where it hits the paddle
            self.ball.speed_x = relative_x * 5
            self.ball.speed_y = -abs(self.ball.speed_y)  # Always bounce up
        
        # Ball and wall collisions
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.rect.top <= 0:
            self.ball.bounce('vertical')
        # Ball falls below screen (lose a life)
        if self.ball.rect.bottom >= self.screen_height:
            # In a full game, this would reduce lives
            # For now, we'll just reset the ball position
            self.ball.rect.x = self.screen_width // 2
            self.ball.rect.y = self.screen_height // 2
            self.ball.speed_x = 5.0
            self.ball.speed_y = -5.0
    
    def _check_game_conditions(self) -> None:
        """
        Check win/lose conditions and update game state accordingly.
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in self.bricks if brick.destroyed)
        
        # Check win condition
        self.score.check_win_condition(destroyed_count, len(self.bricks))
        
        # Check lose condition (simplified - no lives in this implementation)
        # In a full game, this would check remaining lives
        if self.score.game_over:
            # Game over logic here
            pass
    
    def _render(self, screen) -> None:
        """
        Render all game elements to the screen.

        Args:
            screen: Pygame surface to render to
        """
        # Fill the screen with black
        screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(
            screen,
            (255, 255, 255),
            (self.ball.rect.centerx, self.ball.rect.centery),
            self.ball.radius
        )
        
        # Draw the paddle
        pygame.draw.rect(
            screen,
            (255, 255, 255),
            self.paddle.rect
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()