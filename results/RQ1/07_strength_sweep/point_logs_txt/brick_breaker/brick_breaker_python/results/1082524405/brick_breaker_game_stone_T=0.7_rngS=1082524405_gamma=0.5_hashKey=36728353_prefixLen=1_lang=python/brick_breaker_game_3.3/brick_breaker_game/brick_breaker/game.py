"""Game orchestration module for the brick breaker game."""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import resolve_collision
from .score import Score


class Game:
    """Orchestrates the game lifecycle, handling updates and rendering."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with screen dimensions.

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
        self.score.set_max_bricks(len(self.bricks))
        
        # Game state
        self.running = False
        
    def _create_bricks(self) -> None:
        """Create the brick layout for the game."""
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
                self.bricks.append(Brick(x, y, brick_width, brick_height, 10))

    def run(self) -> str:
        """Run the main game loop.

        Returns:
            str: A success message when the game ends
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
                    
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
                
            # Update game state
            self.ball.move()
            
            # Resolve collisions
            resolve_collision(self.ball, self.paddle, self.bricks)
            
            # Update score
            self.score.update(self.bricks)
            
            # Check win condition
            if self.score.is_game_won(self.bricks):
                self.running = False
                
            # Check lose condition
            if self.score.is_game_lost(self.ball.y, self.screen_height):
                self.running = False
            
            # Drawing
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(screen, (255, 255, 255), 
                             (int(self.ball.x), int(self.ball.y)), 
                             int(self.ball.radius))
            
            # Draw paddle
            pygame.draw.rect(screen, (255, 255, 255), 
                           (int(self.paddle.x), int(self.paddle.y), 
                            int(self.paddle.width), int(self.paddle.height)))
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.is_destroyed():
                    pygame.draw.rect(screen, (255, 0, 0), 
                                   (int(brick.x), int(brick.y), 
                                    int(brick.width), int(brick.height)))
            
            # Update display
            pygame.display.flip()
            clock.tick(60)  # 60 FPS
            
        pygame.quit()
        return "Game completed successfully"