"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, user input processing,
and coordination between game entities.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the main game logic and flow.
    
    This class manages the game state, handles user input,
    updates game entities, and controls the game loop.
    """

    def __init__(self, screen_size: Tuple[int, int] = (800, 600), 
                 grid_size: Tuple[int, int] = (40, 30)) -> None:
        """
        Initialize the game with screen and grid dimensions.
        
        Args:
            screen_size: The dimensions of the game window (width, height)
            grid_size: The number of cells in the grid (width, height)
        """
        self.screen_size = screen_size
        self.grid_size = grid_size
        self.segment_size = screen_size[0] // grid_size[0]
        
        # Initialize game entities
        self.snake = Snake(
            initial_position=(grid_size[0] // 2 * self.segment_size, 
                             grid_size[1] // 2 * self.segment_size),
            segment_size=self.segment_size
        )
        self.food = Food(grid_size=grid_size, segment_size=self.segment_size)
        self.food.generate_food(self.snake.segments)
        
        # Game state
        self.running = False
        self.score = 0
        self.clock = pygame.time.Clock()
        
        # Initialize pygame display
        self.screen = pygame.display.set_mode(screen_size)
        pygame.display.set_caption("Python Snake Game")
        
        # Font for score display
        self.font = pygame.font.Font(None, 36)

    def handle_input(self) -> None:
        """
        Process user input for controlling the snake.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((1, 0))

    def update(self) -> None:
        """
        Update game state for one frame.
        """
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        if (Collision.check_snake_boundary_collision(self.snake, self.screen_size) or
            Collision.check_snake_self_collision(self.snake)):
            self.running = False
            return
            
        # Check for food collision
        if Collision.check_snake_food_collision(self.snake, self.food):
            self.snake.grow()
            self.food.generate_food(self.snake.segments)
            self.score += 1

    def render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.segments:
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
        
        # Draw food
        pygame.draw.rect(
            self.screen,
            (255, 0, 0),
            pygame.Rect(self.food.position[0], self.food.position[1], 
                       self.segment_size, self.segment_size)
        )
        
        # Draw score
        score_text = self.font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()

    def run_game(self) -> None:
        """
        Run the main game loop.
        """
        self.running = True
        
        while self.running:
            self.handle_input()
            self.update()
            self.render()
            self.clock.tick(10)  # Control game speed (10 FPS)