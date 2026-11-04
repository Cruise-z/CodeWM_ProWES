"""
Game orchestration module for the Brick Breaker game.

This module coordinates the game lifecycle, managing the main game loop,
entities (ball, paddle, bricks), and game rules (collision detection, scoring).
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    check_ball_paddle_collision,
    check_ball_brick_collision,
    check_wall_collision
)
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game.
    
    This class manages the game state, entities, and the main game loop.
    It handles user input, updates game objects, checks for collisions,
    and manages scoring and win/lose conditions.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game objects
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks - 8 rows, 10 columns
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 30
        brick_offset_y = 60
        
        for row in range(8):
            for col in range(10):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), 
                         (0, 255, 0), (0, 0, 255), (75, 0, 130)]
                color = colors[row % len(colors)]
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Game state
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        self.running = False
        self.clock = pygame.time.Clock()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state and runs the continuous
        game loop until the game is exited.
        """
        self.running = True
        while self.running:
            self._handle_events()
            self._update()
            self._render()
            self.clock.tick(60)  # Cap at 60 FPS

    def _handle_events(self) -> None:
        """
        Handle pygame events including user input and window events.
        
        Processes keyboard input for paddle movement and window close events.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _update(self) -> None:
        """
        Update game state for one frame.
        
        Handles ball movement, collision detection, paddle movement,
        and game state updates.
        """
        # Handle paddle input
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move(-1)
        if keys[pygame.K_RIGHT]:
            self.paddle.move(1)
            
        # Keep paddle within screen bounds
        left_bound, right_bound = self.paddle.get_bounds()
        if left_bound < 0:
            self.paddle.set_position(self.paddle.width // 2, self.paddle.y)
        elif right_bound > self.screen_width:
            self.paddle.set_position(self.screen_width - self.paddle.width // 2, self.paddle.y)
        
        # Update ball position
        self.ball.move()
        
        # Check wall collisions
        ball_rect = (self.ball.rect.x, self.ball.rect.y, 
                    self.ball.rect.width, self.ball.rect.height)
        wall_collisions = check_wall_collision(ball_rect, self.screen_width, self.screen_height)
        
        # Handle wall collisions
        if wall_collisions[0] or wall_collisions[1]:  # Left or right wall
            self.ball.bounce(horizontal=True)
        if wall_collisions[2]:  # Top wall
            self.ball.bounce(vertical=True)
        if wall_collisions[3]:  # Bottom wall (lose life)
            self.score.lose_life()
            # Reset ball position
            self.ball.set_position(self.screen_width // 2, self.screen_height // 2)
            self.ball.speed_x = 5.0
            self.ball.speed_y = -5.0
            
            # Check if game over
            if self.score.is_game_over():
                self.running = False
                
        # Check paddle collision
        paddle_rect = (self.paddle.rect.x, self.paddle.rect.y, 
                      self.paddle.rect.width, self.paddle.rect.height)
        if check_ball_paddle_collision(ball_rect, paddle_rect):
            self.ball.bounce(vertical=True)
            
        # Check brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed():
                brick_rect = (brick.rect.x, brick.rect.y, 
                            brick.rect.width, brick.rect.height)
                if check_ball_brick_collision(ball_rect, brick_rect):
                    brick.destroy()
                    self.ball.bounce(vertical=True)
                    self.score.update()
                    break  # Only one brick can be hit per frame
                    
        # Check win condition
        if self.score.is_win():
            self.running = False

    def _render(self) -> None:
        """
        Render all game elements to the screen.
        
        Clears the screen and draws all game objects including the ball,
        paddle, bricks, and score information.
        """
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(self.screen, (255, 255, 255), 
                          (int(self.ball.x), int(self.ball.y)), 
                          self.ball.radius)
        
        # Draw paddle
        pygame.draw.rect(self.screen, (255, 255, 255), self.paddle.rect)
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(self.screen, brick.color, brick.rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        lives_text = font.render(f"Lives: {self.score.get_lives()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()