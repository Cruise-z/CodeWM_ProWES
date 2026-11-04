"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinating the behavior of
the ball, paddle, bricks, and score system.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """Main game class that orchestrates the Brick Breaker gameplay."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with screen dimensions and create game entities.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Create game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Initialize bricks
        self._initialize_bricks()

    def _initialize_bricks(self) -> None:
        """Create and position the bricks at the top of the screen."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (self.screen_width - (10 * (brick_width + brick_padding))) // 2
        
        # Create multiple rows of bricks
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = 50 + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))

    def _handle_input(self) -> None:
        """Process player input for paddle movement."""
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move('left', self.screen_width)
        if keys[pygame.K_RIGHT]:
            self.paddle.move('right', self.screen_width)

    def _update_game_state(self) -> None:
        """Update the positions of game entities and check for collisions."""
        # Move the ball
        self.ball.move()
        
        # Check for wall collisions
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.rect.top <= 0:
            self.ball.bounce('vertical')
            
        # Check for paddle collision
        if check_collision(self.ball.rect, self.paddle.rect):
            bounce_type = handle_ball_paddle_collision(self.ball.rect, self.paddle.rect)
            self.ball.bounce(bounce_type)
            
        # Check for brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball.rect, brick.rect):
                bounce_type = handle_ball_brick_collision(self.ball.rect, brick.rect)
                self.ball.bounce(bounce_type)
                brick.destroy()
                self.score.update(brick_destroyed=True)
                break
                
        # Check if ball is missed
        if self.ball.rect.bottom > self.screen_height:
            self.score.update(ball_missed=True)
            
        # Check win condition
        self.score.check_win_condition(self.bricks)

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes Pygame, runs the game loop, and handles
        the game's lifecycle including rendering and updating game state.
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
                    
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Render everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw paddle
            pygame.draw.rect(screen, (255, 255, 255), self.paddle.rect)
            
            # Draw ball
            pygame.draw.circle(screen, (255, 255, 255), 
                              (self.ball.rect.centerx, self.ball.rect.centery), 
                              self.ball.radius)
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.destroyed:
                    pygame.draw.rect(screen, brick.color, brick.rect)
                    
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            
            # Draw lives
            lives_text = font.render(f"Lives: {self.score.lives}", True, (255, 255, 255))
            screen.blit(lives_text, (10, 50))
            
            # Update display
            pygame.display.flip()
            
            # Cap the frame rate
            clock.tick(60)
            
            # Check for game over conditions
            if self.score.game_lost or self.score.game_won:
                # Display game over message
                game_over_font = pygame.font.Font(None, 72)
                if self.score.game_won:
                    game_over_text = game_over_font.render("You Win!", True, (0, 255, 0))
                else:
                    game_over_text = game_over_font.render("Game Over", True, (255, 0, 0))
                
                screen.blit(game_over_text, (self.screen_width//2 - 150, self.screen_height//2 - 50))
                pygame.display.flip()
                
                # Wait a bit before quitting
                pygame.time.wait(3000)
                running = False
                
        pygame.quit()