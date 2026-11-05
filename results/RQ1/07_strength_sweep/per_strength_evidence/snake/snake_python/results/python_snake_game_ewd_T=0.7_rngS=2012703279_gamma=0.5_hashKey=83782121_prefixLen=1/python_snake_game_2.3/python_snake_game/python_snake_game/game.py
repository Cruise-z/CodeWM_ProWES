"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that manages the game lifecycle and interactions.
    
    This class handles the game loop, user input, and coordination between
    the snake, food, and collision systems.
    """
    
    def __init__(self, screen_size: Tuple[int, int] = (600, 600), 
                 grid_size: Tuple[int, int] = (20, 20)):
        """
        Initialize the game with screen and grid dimensions.
        
        Args:
            screen_size: The dimensions of the game window (width, height)
            grid_size: The dimensions of the game grid (width, height)
        """
        self._screen_size = screen_size
        self._grid_size = grid_size
        self._cell_size = (
            screen_size[0] // grid_size[0],
            screen_size[1] // grid_size[1]
        )
        
        # Initialize game objects
        self._snake = Snake()
        self._food = Food(grid_size)
        self._collision = Collision(grid_size)
        
        # Game state
        self._running = False
        self._score = 0
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the final game result
        """
        # Initialize pygame
        pygame.init()
        
        # Create the game window
        screen = pygame.display.set_mode(self._screen_size)
        pygame.display.set_caption("Python Snake Game")
        
        # Create clock for controlling frame rate
        clock = pygame.time.Clock()
        
        # Set up font for score display
        font = pygame.font.Font(None, 36)
        
        # Main game loop
        self._running = True
        while self._running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle arrow key inputs for direction changes
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
            
            # Update game state
            self._update_game_state()
            
            # Render everything
            self._render(screen, font)
            
            # Control game speed
            clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        
        # Return game result
        return "Game ended successfully"
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision checking, and
        food generation when needed.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision_result = self._collision.check_collision(self._snake, self._food)
        
        # Handle different collision types
        if collision_result == "self_collision":
            self._running = False
        elif collision_result == "boundary_collision":
            self._running = False
        elif collision_result == "food_consumed":
            # Grow the snake and generate new food
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
    
    def _render(self, screen: pygame.Surface, font: pygame.font.Font) -> None:
        """
        Render the game state to the screen.
        
        Args:
            screen: The pygame surface to draw on
            font: The font to use for text rendering
        """
        # Fill the screen with black background
        screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.get_segments():
            rect = pygame.Rect(
                segment[0] * self._cell_size[0],
                segment[1] * self._cell_size[1],
                self._cell_size[0],
                self._cell_size[1]
            )
            pygame.draw.rect(screen, (0, 255, 0), rect)  # Green snake
        
        # Draw food
        food_pos = self._food.get_position()
        food_rect = pygame.Rect(
            food_pos[0] * self._cell_size[0],
            food_pos[1] * self._cell_size[1],
            self._cell_size[0],
            self._cell_size[1]
        )
        pygame.draw.rect(screen, (255, 0, 0), food_rect)  # Red food
        
        # Draw score
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()