"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the game flow.
    
    This class manages the game state, handles user input, updates game objects,
    and renders the game screen.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20) -> None:
        """
        Initialize the game with specified dimensions and settings.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment and grid cell in pixels
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._segment_size = segment_size
        
        # Calculate grid dimensions based on screen size and segment size
        self._grid_width = screen_width // segment_size
        self._grid_height = screen_height // segment_size
        
        # Initialize game objects
        self._snake = Snake((segment_size, segment_size), segment_size)
        self._food = Food(self._grid_width, self._grid_height, segment_size)
        self._collision = Collision(screen_width, screen_height, segment_size)
        
        # Initialize Pygame display
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
        # Game state variables
        self._game_over = False
        self._score = 0

    def _handle_input(self) -> None:
        """
        Handle user input for controlling the snake.
        
        Processes keyboard events to change the snake's direction.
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
        
        This method handles the core game logic such as moving the snake,
        checking for collisions, and managing food consumption.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        snake_head = self._snake.head
        food_position = self._food.get_position()
        
        # Check if snake ate food
        if self._collision.check_collision(snake_head, food_position):
            self._snake.grow()
            self._food.generate_food(self._snake.segments)
            self._score += 10
            
        # Check boundary collision
        if self._collision.check_boundary_collision(snake_head):
            self._game_over = True
            
        # Check self collision
        if self._snake.check_collision_with_self():
            self._game_over = True

    def _draw_game_objects(self) -> None:
        """
        Draw all game objects to the screen.
        
        Renders the snake, food, and score on the game display.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._segment_size, self._segment_size)
            )
        
        # Draw food
        food_pos = self._food.get_position()
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self._segment_size, self._segment_size)
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()

    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Controls the flow of the game, handling input, updating state,
        and rendering graphics until the game ends.
        
        Returns:
            A string indicating the game result ("game_over" or "quit")
        """
        running = True
        
        # Generate initial food position
        self._food.generate_food(self._snake.segments)
        
        while running and not self._game_over:
            # Handle user input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_game_objects()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
            
            # Check for quit event
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                    
        # Return game result
        if self._game_over:
            return "game_over"
        else:
            return "quit"