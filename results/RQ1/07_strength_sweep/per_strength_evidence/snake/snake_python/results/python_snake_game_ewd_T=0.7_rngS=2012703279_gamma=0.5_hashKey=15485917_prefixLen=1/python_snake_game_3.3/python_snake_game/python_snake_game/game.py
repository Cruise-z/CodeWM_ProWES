"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the main game loop and manages game state."""
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 grid_size: int = 20, initial_snake_length: int = 3) -> None:
        """
        Initialize the Game with screen dimensions and settings.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
            grid_size: Size of grid cells (default: 20)
            initial_snake_length: Initial length of the snake (default: 3)
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._grid_size = grid_size
        self._initial_snake_length = initial_snake_length
        
        # Initialize pygame display
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Initialize game objects
        self._snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2),
            initial_length=initial_snake_length
        )
        self._food = Food(screen_width, screen_height, grid_size)
        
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
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        snake_head = self._snake.head
        food_position = self._food.position
        
        # Check collision with food
        if Collision.check_collision_with_food(snake_head, food_position):
            self._snake.grow()
            self._food.generate_food()
            self._score += 10
            
        # Check collision with walls
        if Collision.check_collision_with_walls(
            snake_head, 
            self._screen_width, 
            self._screen_height, 
            self._grid_size
        ):
            self._game_over = True
            
        # Check collision with self
        if Collision.check_collision_with_self(
            self._snake.body, 
            snake_head
        ):
            self._game_over = True
    
    def _draw_game_objects(self) -> None:
        """
        Draw all game objects on the screen.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.body:
            pygame.draw.rect(
                self._screen, 
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._grid_size, self._grid_size)
            )
        
        # Draw food
        pygame.draw.rect(
            self._screen, 
            (255, 0, 0),  # Red color
            pygame.Rect(self._food.position[0], self._food.position[1], 
                       self._grid_size, self._grid_size)
        )
        
        # Draw score
        score_text = self._font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self._game_over:
            game_over_text = self._font.render("Game Over! Press R to restart or Q to quit", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self._screen_width//2, self._screen_height//2))
            self._screen.blit(game_over_text, text_rect)
        
        # Update display
        pygame.display.flip()
    
    def _handle_game_over_input(self) -> None:
        """
        Handle input when game is over (restart or quit).
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_r:
                    # Restart game
                    self._restart_game()
                elif event.key == pygame.K_q:
                    # Quit game
                    self._game_over = True
    
    def _restart_game(self) -> None:
        """
        Reset the game state to start a new game.
        """
        self._snake = Snake(
            initial_position=(self._screen_width // 2, self._screen_height // 2),
            initial_length=self._initial_snake_length
        )
        self._food = Food(self._screen_width, self._screen_height, self._grid_size)
        self._game_over = False
        self._score = 0
    
    def run_game(self) -> None:
        """
        Run the main game loop until the game is over.
        """
        running = True
        
        while running:
            # Handle events
            if self._game_over:
                self._handle_game_over_input()
            else:
                self._handle_events()
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_game_objects()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
            
            # Check if user wants to quit
            if self._game_over and not self._game_over:
                running = False