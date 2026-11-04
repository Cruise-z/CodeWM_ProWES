"""
Game orchestration module for the Python Snake Game.

This module manages the overall game lifecycle, including initializing game components,
handling the main game loop, processing user input, updating game state, and rendering
the game display using Pygame.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the main game loop and manages game components.
    
    This class handles the initialization of game elements, the main game loop,
    input processing, game state updates, and rendering.
    """
    
    def __init__(self, screen_size: Tuple[int, int] = (800, 600), 
                 grid_size: Tuple[int, int] = (20, 20),
                 initial_speed: int = 10):
        """
        Initialize the game with specified parameters.
        
        Args:
            screen_size: The dimensions of the game window (width, height).
            grid_size: The dimensions of the game grid (width, height).
            initial_speed: Initial game speed (frames per second).
        """
        # Game configuration
        self._screen_size = screen_size
        self._grid_size = grid_size
        self._initial_speed = initial_speed
        
        # Game components
        self._snake = Snake()
        self._food = Food(grid_size)
        self._collision = Collision(grid_size)
        
        # Game state
        self._running = False
        self._score = 0
        self._speed = initial_speed
        
        # Pygame setup
        pygame.init()
        self._screen = pygame.display.set_mode(screen_size)
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        This method initializes the game state, processes events, updates game logic,
        and renders the display until the game is exited.
        
        Returns:
            str: Status message indicating successful execution.
        """
        self._running = True
        self._score = 0
        self._speed = self._initial_speed
        
        while self._running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_input(event.key)
            
            # Update game state
            self._update_game_state()
            
            # Render the game
            self._render()
            
            # Control game speed
            self._clock.tick(self._speed)
        
        return "Game executed successfully"
    
    def _handle_input(self, key: int) -> None:
        """
        Process keyboard input to control snake direction.
        
        Args:
            key: The pressed keyboard key.
        """
        # Define direction mappings
        direction_map = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Update snake direction if valid key pressed
        if key in direction_map:
            new_direction = direction_map[key]
            # Prevent 180-degree turns
            if (new_direction[0] != -self._snake._direction[0] or 
                new_direction[1] != -self._snake._direction[1]):
                self._snake.change_direction(new_direction)
    
    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision checking.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if self._collision.check_collision(self._snake, self._food):
            # Handle different collision types
            if self._collision.check_boundary_collision(self._snake.head):
                # Game over due to boundary collision
                self._running = False
            elif self._collision.check_self_collision(self._snake):
                # Game over due to self collision
                self._running = False
            elif self._collision.check_food_collision(self._snake.head, self._food):
                # Food eaten - grow snake and generate new food
                self._snake.grow()
                self._food.generate_food()
                self._score += 1
                # Increase speed slightly with each food eaten
                self._speed = min(self._speed + 0.5, 20)
    
    def _render(self) -> None:
        """
        Render the game display including snake, food, and score.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color
                pygame.Rect(
                    segment[0] * (self._screen_size[0] // self._grid_size[0]),
                    segment[1] * (self._screen_size[1] // self._grid_size[1]),
                    self._screen_size[0] // self._grid_size[0],
                    self._screen_size[1] // self._grid_size[1]
                )
            )
        
        # Draw food
        food_pos = self._food.position
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),  # Red color
            pygame.Rect(
                food_pos[0] * (self._screen_size[0] // self._grid_size[0]),
                food_pos[1] * (self._screen_size[1] // self._grid_size[1]),
                self._screen_size[0] // self._grid_size[0],
                self._screen_size[1] // self._grid_size[1]
            )
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()