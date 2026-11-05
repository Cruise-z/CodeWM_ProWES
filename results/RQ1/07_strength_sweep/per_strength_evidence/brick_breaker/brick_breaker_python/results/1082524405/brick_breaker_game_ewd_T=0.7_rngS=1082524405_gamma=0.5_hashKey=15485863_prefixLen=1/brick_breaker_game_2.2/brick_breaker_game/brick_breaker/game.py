"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, initializes game components,
and coordinates the interaction between game entities.
"""

import pygame
from typing import List, Tuple
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import (
    handle_ball_paddle_collision,
    handle_ball_brick_collision,
    handle_wall_collision
)
from brick_breaker.score import Score


class Game:
    """
    Manages the overall game lifecycle and coordination of game entities.
    
    This class handles the main game loop, initializes game components,
    and manages the interaction between the ball, paddle, bricks, and score.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600):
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
        
        # Create clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Initialize game components
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle = Paddle(
            x=screen_width // 2,
            y=screen_height - 50
        )
        
        # Create bricks - 10 rows of 8 bricks each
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
                    255, 
                    100 + row * 15, 
                    100 + row * 10
                )
                
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Initialize score tracking
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state
        self.running = False
        self.game_over = False
        self.win = False
        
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
                    
            # Handle input for paddle movement
            keys = pygame.key.get_pressed()
            direction = 0
            if keys[pygame.K_LEFT]:
                direction = -1
            elif keys[pygame.K_RIGHT]:
                direction = 1
                
            # Move paddle
            self.paddle.move(direction)
            self.paddle.keep_in_bounds(self.screen_width)
            
            # Update ball position
            self.ball.move()
            
            # Handle collisions
            self._handle_collisions()
            
            # Check game over conditions
            self._check_game_over()
            
            # Draw everything
            self._draw()
            
            # Control frame rate
            self.clock.tick(60)
            
        pygame.quit()
        
    def _handle_collisions(self) -> None:
        """
        Handle all collision detections and responses.
        
        This method checks for collisions between the ball and other game entities
        and responds appropriately by updating positions, scores, and game state.
        """
        # Wall collisions
        horizontal_bounce, vertical_bounce = handle_wall_collision(
            self.ball.rect,
            self.screen_width,
            self.screen_height
        )
        
        if horizontal_bounce or vertical_bounce:
            self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
            
        # Paddle collision
        if handle_ball_paddle_collision(self.ball.rect, self.paddle.rect):
            # Simple bounce off paddle
            self.ball.bounce(vertical=True)
            
        # Brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed() and handle_ball_brick_collision(self.ball.rect, brick.rect):
                brick.destroy()
                self.ball.bounce(vertical=True)
                self.score.increment_bricks_destroyed()
                self.score.update()
                
    def _check_game_over(self) -> None:
        """
        Check if the game has ended (win or lose conditions).
        
        This method evaluates whether the player has won (all bricks destroyed)
        or lost (ball fell below paddle) and updates game state accordingly.
        """
        # Check win condition
        if self.score.is_win():
            self.win = True
            self.running = False
            
        # Check loss condition
        if self.score.is_loss(self.ball.rect.y, self.screen_height):
            self.game_over = True
            self.running = False
            
    def _draw(self) -> None:
        """
        Draw all game elements to the screen.
        
        This method clears the screen and redraws the ball, paddle, bricks, and score.
        """
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw paddle
        pygame.draw.rect(self.screen, (255, 255, 255), self.paddle.rect)
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            self.ball.get_center(),
            self.ball.radius
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(self.screen, brick.color, brick.rect)
                
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw win/lose message
        if self.win:
            win_text = font.render("You Win!", True, (0, 255, 0))
            text_rect = win_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(win_text, text_rect)
        elif self.game_over:
            lose_text = font.render("Game Over", True, (255, 0, 0))
            text_rect = lose_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(lose_text, text_rect)
            
        # Update display
        pygame.display.flip()