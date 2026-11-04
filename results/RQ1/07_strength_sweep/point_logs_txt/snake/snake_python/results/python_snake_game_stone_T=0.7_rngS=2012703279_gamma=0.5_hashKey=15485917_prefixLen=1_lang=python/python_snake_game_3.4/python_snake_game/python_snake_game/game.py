"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection.
"""

from typing import Tuple, List
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the main game loop and manages game state."""
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 cell_size: int = 20, initial_snake_length: int = 3) -> None:
        """
        Initialize the game with screen dimensions and settings.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            cell_size: Size of each grid cell in pixels
            initial_snake_length: Initial length of the snake in segments
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._cell_size = cell_size
        self._initial_snake_length = initial_snake_length
        
        # Initialize pygame display
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Initialize game objects
        self._snake = Snake(
            initial_position=(screen_width // cell_size // 2, 
                             screen_height // cell_size // 2),
            initial_length=initial_snake_length
        )
        self._food = Food(screen_width, screen_height, cell_size)
        self._collision = Collision()
        
        # Game state
        self._game_over = False
        self._score = 0
        self._clock = pygame.time.Clock()
        
        # Font for score display
        self._font = pygame.font.Font(None, 36)
    
    def _handle_events(self) -> None:
        """
        Handle pygame events including keyboard input for direction changes.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self._snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self._snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self._snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self._snake.change_direction((1, 0))
    
    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision detection.
        """
        # Move the snake
        self._snake.move()
        
        # Get current snake head and segments
        snake_head = self._snake.head
        snake_segments = self._snake.segments
        
        # Get current food position
        food_position = self._food.position
        
        # Check for collisions
        collision_type = self._collision.check_collision(
            snake_head=snake_head,
            food_position=food_position,
            screen_width=self._screen_width,
            screen_height=self._screen_height,
            cell_size=self._cell_size,
            snake_segments=snake_segments
        )
        
        # Handle different collision types
        if collision_type == "wall" or collision_type == "self":
            self._game_over = True
        elif collision_type == "food":
            # Increase score
            self._score += 1
            
            # Grow the snake
            self._snake.grow()
            
            # Generate new food
            self._food.generate_food(snake_segments)
    
    def _draw_game_objects(self) -> None:
        """
        Draw all game objects on the screen.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            rect = pygame.Rect(
                segment[0] * self._cell_size,
                segment[1] * self._cell_size,
                self._cell_size,
                self._cell_size
            )
            pygame.draw.rect(self._screen, (0, 255, 0), rect)
        
        # Draw food
        food_rect = pygame.Rect(
            self._food.position[0] * self._cell_size,
            self._food.position[1] * self._cell_size,
            self._cell_size,
            self._cell_size
        )
        pygame.draw.rect(self._screen, (255, 0, 0), food_rect)
        
        # Draw score
        score_text = self._font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            String indicating the outcome of the game ("game_over" or "quit")
        """
        running = True
        
        while running and not self._game_over:
            # Handle events
            self._handle_events()
            
            # Update game state
            self._update_game_state()
            
            # Draw game objects
            self._draw_game_objects()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
        
        # Game over handling
        if self._game_over:
            # Display game over message
            game_over_text = self._font.render("Game Over! Press any key to quit.", 
                                              True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self._screen_width//2, 
                                                       self._screen_height//2))
            self._screen.blit(game_over_text, text_rect)
            pygame.display.flip()
            
            # Wait for player to press a key
            waiting = True
            while waiting:
                for event in pygame.event.get():
                    if event.type == pygame.QUIT:
                        waiting = False
                        return "quit"
                    elif event.type == pygame.KEYDOWN:
                        waiting = False
                        return "game_over"
        
        return "quit"