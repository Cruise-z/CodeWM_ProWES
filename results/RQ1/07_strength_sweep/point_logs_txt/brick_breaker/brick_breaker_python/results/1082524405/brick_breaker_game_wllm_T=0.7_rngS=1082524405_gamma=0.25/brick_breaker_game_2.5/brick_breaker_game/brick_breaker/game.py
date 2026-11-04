"""
Game orchestration module for the Brick Breaker game.

This module coordinates the game lifecycle, managing the ball, paddle,
bricks, and score objects while handling the main game loop.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, get_collision_direction, handle_ball_collision
from .score import Score


class Game:
    """Orchestrates the Brick Breaker game lifecycle and interactions."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.running = False

    def _create_bricks(self) -> None:
        """Create and position the bricks at the top of the screen."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_rows = 5
        brick_cols = 10
        
        start_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))

    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Check collision with walls
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.rect.top <= 0:
            self.ball.bounce('vertical')
            
        # Check collision with paddle
        if check_collision(self.ball.rect, self.paddle.rect):
            collision_direction = get_collision_direction(self.ball.rect, self.paddle.rect)
            self.ball.bounce(collision_direction)
            # Adjust ball position to prevent sticking
            handle_ball_collision(self.ball.rect, self.paddle.rect, collision_direction)
            
        # Check collision with bricks
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball.rect, brick.rect):
                collision_direction = get_collision_direction(self.ball.rect, brick.rect)
                self.ball.bounce(collision_direction)
                handle_ball_collision(self.ball.rect, brick.rect, collision_direction)
                brick.destroy()
                self.score.update()
                break  # Only handle one collision per frame to avoid multiple brick destruction
                
        # Check lose condition (ball falls below screen)
        self.score.check_lose_condition(self.ball.rect.y, self.screen_height)

    def _update_game_state(self) -> None:
        """Update the game state including score and win condition."""
        # Check win condition
        destroyed_bricks = sum(1 for brick in self.bricks if brick.destroyed)
        self.score.check_win_condition(destroyed_bricks, len(self.bricks))
        
        # Update ball position
        self.ball.move()

    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, runs the game until exit condition is met,
        then cleans up resources.
        """
        pygame.init()
        
        try:
            screen = pygame.display.set_mode((self.screen_width, self.screen_height))
            pygame.display.set_caption("Brick Breaker")
            clock = pygame.time.Clock()
            
            self.running = True
            
            while self.running and not self.score.game_over:
                # Handle events
                for event in pygame.event.get():
                    if event.type == pygame.QUIT:
                        self.running = False
                        
                # Handle input for paddle movement
                keys = pygame.key.get_pressed()
                if keys[pygame.K_LEFT]:
                    self.paddle.move('left', self.screen_width)
                if keys[pygame.K_RIGHT]:
                    self.paddle.move('right', self.screen_width)
                    
                # Update game state
                self._update_game_state()
                
                # Handle collisions
                self._handle_collisions()
                
                # Render everything
                screen.fill((0, 0, 0))  # Clear screen with black
                
                # Draw ball
                pygame.draw.circle(
                    screen, 
                    (255, 255, 255), 
                    (self.ball.rect.centerx, self.ball.rect.centery), 
                    self.ball.radius
                )
                
                # Draw paddle
                pygame.draw.rect(
                    screen, 
                    (255, 255, 255), 
                    self.paddle.rect
                )
                
                # Draw bricks
                for brick in self.bricks:
                    if not brick.destroyed:
                        pygame.draw.rect(
                            screen, 
                            brick.color, 
                            brick.rect
                        )
                
                # Draw score
                font = pygame.font.Font(None, 36)
                score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
                screen.blit(score_text, (10, 10))
                
                # Draw win/lose message
                if self.score.win:
                    win_text = font.render("You Win!", True, (0, 255, 0))
                    screen.blit(win_text, (self.screen_width//2 - 50, self.screen_height//2))
                elif self.score.game_over:
                    lose_text = font.render("Game Over", True, (255, 0, 0))
                    screen.blit(lose_text, (self.screen_width//2 - 70, self.screen_height//2))
                
                pygame.display.flip()
                clock.tick(60)  # Cap at 60 FPS
                
        finally:
            pygame.quit()