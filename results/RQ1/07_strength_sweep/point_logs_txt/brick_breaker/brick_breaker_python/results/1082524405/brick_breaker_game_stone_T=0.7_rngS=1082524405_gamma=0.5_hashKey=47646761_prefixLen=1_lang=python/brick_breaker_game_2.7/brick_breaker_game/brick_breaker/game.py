"""
Game orchestration module for the Brick Breaker game.

This module coordinates the game lifecycle, managing the ball, paddle,
bricks, and score while handling the main game loop and event processing.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, ball_paddle_collision, ball_brick_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game.
    
    This class manages the game state, updates game objects, and handles
    the main game loop and event processing.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the Game with screen dimensions and create game objects.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Create game objects
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle = Paddle(
            x=screen_width // 2 - 40,
            y=screen_height - 30
        )
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (10 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        colors = [
            (255, 0, 0),   # Red
            (255, 165, 0), # Orange
            (255, 255, 0), # Yellow
            (0, 255, 0),   # Green
            (0, 0, 255)    # Blue
        ]
        
        for row in range(5):
            color = colors[row]
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Initialize score
        self.score = Score()
        self.score.set_max_points(len(self.bricks) * 10)
        
        # Game state
        self.running = False
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes Pygame, sets up the display, and runs the game until
        the user closes the window or the game ends.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        self.running = True
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Update game state
            self._update()
            
            # Render everything
            screen.fill((0, 0, 0))  # Clear screen with black
            self._render(screen)
            
            # Update display
            pygame.display.flip()
            clock.tick(60)  # 60 FPS
            
        pygame.quit()
    
    def _update(self) -> None:
        """
        Update game objects positions and states.
        
        Handles ball movement, collision detection, and game state updates.
        """
        # Move the ball
        self.ball.move()
        
        # Move the paddle (in a real game, this would be controlled by user input)
        # For simplicity in this basic version, we'll just move it left/right
        # in a continuous pattern
        if self.paddle.x <= 0:
            self.paddle.x = 0
            self.paddle.speed = abs(self.paddle.speed)
        elif self.paddle.x >= self.screen_width - self.paddle.width:
            self.paddle.x = self.screen_width - self.paddle.width
            self.paddle.speed = -abs(self.paddle.speed)
        self.paddle.move('left', self.screen_width)
        
        # Ball collision with walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('x')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('y')
        
        # Ball collision with paddle
        if check_collision(self.ball.rect, self.paddle.rect):
            collision_type = ball_paddle_collision(self.ball.rect, self.paddle.rect)
            if collision_type == 'top':
                self.ball.bounce('y')
            else:
                self.ball.bounce('both')
        
        # Ball collision with bricks
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball.rect, brick.rect):
                collision_side = ball_brick_collision(self.ball.rect, brick.rect)
                brick.destroy()
                
                # Update score
                self.score.update(10)
                
                # Bounce based on collision side
                if collision_side in ['top', 'bottom']:
                    self.ball.bounce('y')
                else:
                    self.ball.bounce('x')
        
        # Ball falls below paddle (lose condition)
        if self.ball.y > self.screen_height:
            # In a real implementation, this would trigger a life loss or game over
            pass
    
    def _render(self, screen: pygame.Surface) -> None:
        """
        Render all game objects to the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        # Draw the ball
        pygame.draw.circle(
            screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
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
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.points}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))